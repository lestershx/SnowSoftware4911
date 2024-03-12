package ca.bcit.infosys.snowsoftware.electronicsignature;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.access.publickey.PublicKeyInfoEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

/**
 * The TimesheetSignature class is responsible for generating and encrypting a signature for a timesheet.
 * It uses SHA-256 hashing algorithm to generate the hash of the timesheet, and RSA encryption algorithm to encrypt the hash.
 */
public class TimesheetSignature {

    /**
     * Manages the persistence of PublicKeyInfo entities.
     */
    private PublicKeyInfoEntityManager publicKeyInfoEntityManager;

    /**
     * Handles CRUD operations for the Employee class.
     */
    private EmployeeEntityManager employeeEntityManager;

    /**
     * The keyManagementSystem variable represents an instance of the KeyManagementSystem class,
     * which is responsible for managing cryptographic keys and related operations.
     */
    private KeyManagementSystem keyManagementSystem;

    /**
     * Initializes a new instance of the TimesheetSignature class.
     *
     * @param publicKeyInfoEntityManager The entity manager used for managing the persistence of PublicKeyInfo entities.
     * @param keyManagementSystem The KeyManagementSystem used for managing cryptographic keys and related operations.
     */
    public TimesheetSignature(PublicKeyInfoEntityManager publicKeyInfoEntityManager, KeyManagementSystem keyManagementSystem) {
        this.publicKeyInfoEntityManager = publicKeyInfoEntityManager;
        this.keyManagementSystem = keyManagementSystem;
    }

    /**
     * Generates a SHA-256 hash value for a given timesheet.
     *
     * @param timesheet The timesheet for which to generate the hash.
     * @return The SHA-256 hash value as a Base64-encoded string.
     * @throws NoSuchAlgorithmException If the SHA-256 algorithm is not available.
     */
    public static String generateSHA256HashOnTimesheet(Timesheet timesheet) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        String timesheetString = timesheet.toString();
        byte[] hash = digest.digest(timesheetString.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(hash);
    }

    /**
     * Encrypts the hash of a timesheet using the employee's private key.
     *
     * @param timesheet  The timesheet for which to encrypt the hash.
     * @param passphrase The passphrase used to decrypt the employee's private key.
     * @return The encrypted hash as a string.
     * @throws Exception If there is an error during the encryption process.
     */
    public String encryptTimesheetHash(Timesheet timesheet, String passphrase) throws Exception {
        // Generate the SHA-256 hash of the timesheet
        String hash = generateSHA256HashOnTimesheet(timesheet);

        // Retrieve the Employee for the current employee
        int employeeId = timesheet.getEmployeeId();
        Employee employee = employeeEntityManager.find(employeeId);

        if (employee == null) {
            throw new IllegalStateException("Employee not found for ID: " + employeeId);
        }

        // Decrypt the private key using the passphrase and salt stored with the Employee
        byte[] salt = Base64.getDecoder().decode(employee.getSalt());
        PrivateKey privateKey = decryptPrivateKey(employee.getEncryptedPrivateKey(), passphrase, salt);

        // Encrypt the hash with the decrypted private key
        return encryptHash(hash, privateKey);
    }

    /**
     * Decrypts an encrypted private key using a passphrase and salt.
     *
     * @param encryptedPrivateKeyBase64 The Base64-encoded encrypted private key.
     * @param passphrase                The passphrase used to decrypt the private key.
     * @param salt                      The salt used for key derivation.
     * @return The decrypted private key.
     * @throws Exception If there is an error during the decryption process.
     */
    private PrivateKey decryptPrivateKey(String encryptedPrivateKeyBase64, String passphrase, byte[] salt) throws Exception {
        byte[] encryptedPrivateKey = Base64.getDecoder().decode(encryptedPrivateKeyBase64);

        // Derive the secret key from passphrase and salt
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(passphrase.toCharArray(), salt, 65536, 256);
        SecretKey secretKey = new SecretKeySpec(factory.generateSecret(spec).getEncoded(), "AES");

        // Decrypt the private key
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedKey = cipher.doFinal(encryptedPrivateKey);

        // Reconstruct the private key from the decrypted bytes
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PKCS8EncodedKeySpec privateKeySpec = new PKCS8EncodedKeySpec(decryptedKey);
        return keyFactory.generatePrivate(privateKeySpec);
    }

    /**
     * Encrypts the given hash using the provided private key.
     *
     * @param hash The hash to be encrypted.
     * @param privateKey The private key used for encryption.
     * @return The encrypted hash as a Base64-encoded string.
     * @throws Exception If there is an error during the encryption process.
     */
    private static String encryptHash(String hash, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, privateKey);
        byte[] encryptedHash = cipher.doFinal(hash.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedHash);
    }
}