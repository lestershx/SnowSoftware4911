package ca.bcit.infosys.snowsoftware.electronicsignature;

import ca.bcit.infosys.snowsoftware.access.publickey.PublicKeyInfoEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.publickey.PublicKeyInfo;
import ca.bcit.infosys.snowsoftware.model.timesheet.Timesheet;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Instant;
import java.util.Arrays;
import java.util.Base64;

/**
 * This class is responsible for managing cryptographic keys and related
 * operations.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named
@RequestScoped
public class KeyManagementSystem {

    /**
     * The NUMBER_OF_BYTES_IN_SALT variable represents the number of bytes
     * in the salt used for cryptographic operations.
     * The default value is 16.
     */
    private static final int NUMBER_BYTES_IN_SALT = 16;

    /**
     * The number of iterations used for a specific operation.
     */
    private static final int NUMBER_ITERATIONS = 65536;

    /**
     * The length of the key in bits.
     * Constant value: 256
     */
    private static final int KEY_LENGTH = 256;

    /**
     * The constant key size used for encryption and decryption operations.
     * The value is set to 2048 bits.
     */
    private static final int KEY_SIZE = 2048;

    /**
     * The maximum range of the IV.
     */
    private static final int MAX_RANGE = 16;

    /**
     * Manages the persistence of entities using the EntityManager.
     */
    @PersistenceContext(unitName = "snow-software-solutions")
    private EntityManager entityManager;

    /**
     * The publicKeyInfoEntityManager variable represents an entity manager
     * for manipulating PublicKeyInfo entities.
     */
    @Inject
    private PublicKeyInfoEntityManager publicKeyInfoEntityManager;

    /**
     * The employeeData variable is an instance of the EmployeeData class.
     */
    @Inject
    private EmployeeData employeeData;

    /**
     * Generates a random salt as a byte array using SecureRandom.
     *
     * @return a randomly generated salt as a byte array
     */
    public byte[] generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[NUMBER_BYTES_IN_SALT];
        random.nextBytes(salt);
        return salt;
    }

    /**
     * Generates a key pair using the RSA algorithm.
     *
     * @return the generated key pair.
     * @throws NoSuchAlgorithmException if the RSA algorithm is not available.
     */
    public KeyPair generateKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(KEY_SIZE);
        return keyGen.generateKeyPair();
    }

    /**
     * Encrypts a private key using a passphrase and salt.
     *
     * @param privateKey the private key to encrypt
     * @param passphrase the passphrase used for encryption
     * @param salt       the salt used for encryption
     * @return the Base64-encoded encrypted private key
     * @throws Exception if an error occurs during encryption
     */
    public String encryptPrivateKey(PrivateKey privateKey, String passphrase,
                                    byte[] salt)
            throws NoSuchAlgorithmException, InvalidKeySpecException,
            NoSuchPaddingException,
            InvalidKeyException, IllegalBlockSizeException,
            BadPaddingException, InvalidAlgorithmParameterException {
        byte[] privateKeyBytes = privateKey.getEncoded();

        SecretKeyFactory factory = SecretKeyFactory.getInstance(
                "PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(passphrase.toCharArray(), salt,
                NUMBER_ITERATIONS,
                KEY_LENGTH);
        SecretKey tmp = factory.generateSecret(spec);
        SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), "AES");

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        // Generate a new Initialization Vector (IV)
        SecureRandom randomSecureRandom = new SecureRandom();
        byte[] iv = new byte[cipher.getBlockSize()];
        randomSecureRandom.nextBytes(iv);
        IvParameterSpec ivParams = new IvParameterSpec(iv);

        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivParams);
        byte[] encryptedPrivateKeyBytes = cipher.doFinal(privateKeyBytes);

        // Concatenate IV and encrypted data
        byte[] combinedIvAndEncrypted =
                new byte[iv.length + encryptedPrivateKeyBytes.length];
        System.arraycopy(iv, 0, combinedIvAndEncrypted, 0, iv.length);
        System.arraycopy(encryptedPrivateKeyBytes, 0, combinedIvAndEncrypted,
                iv.length, encryptedPrivateKeyBytes.length);

        return Base64.getEncoder().encodeToString(combinedIvAndEncrypted);
    }

    /**
     * This method is used to create cryptographic materials for a user.
     * It generates a salt, a public/private key pair, and encrypts the
     * private key using a passphrase and salt.
     * The public key is converted to a string and stored in the database.
     * The user's encrypted private key, salt, and a PublicKeyInfo object are
     * then persisted in the database.
     *
     * @param employee   the employee for whom to create cryptographic materials
     * @param passphrase the passphrase used for encrypting the private key
     * @throws Exception if an error occurs during the process
     */
    @Transactional
    public void createUserCryptoMaterials(Employee employee,
                                          String passphrase) throws Exception {
        Employee managedEmployee = entityManager.merge(employee);

        // Generate a salt
        byte[] salt = generateSalt();

        // Generate a public/private key pair
        KeyPair keyPair = generateKeyPair();

        // Encrypt the private key using the passphrase and salt
        String encryptedPrivateKey = encryptPrivateKey(keyPair.getPrivate(),
                passphrase, salt);

        // Convert public key to a string (to store in the database)
        String publicKeyString =
                Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());

        // Create a PublicKeyInfo object
        PublicKeyInfo publicKeyInfo = new PublicKeyInfo();
        publicKeyInfo.setEmployee(managedEmployee);
        publicKeyInfo.setPublicKey(publicKeyString);
        publicKeyInfo.setTimestamp(Instant.now());

        managedEmployee.setEncryptedPrivateKey(encryptedPrivateKey);
        managedEmployee.setSalt(Base64.getEncoder().encodeToString(salt));

        // These two setters are required to prevent an error
        // that occurs where a null is received after the first login
        // and the timesheet is edited and an electronic signature is attempted
        employee.setEncryptedPrivateKey(encryptedPrivateKey);
        employee.setSalt(Base64.getEncoder().encodeToString(salt));

        // Persist the PublicKeyInfo object in the database
        publicKeyInfoEntityManager.persist(publicKeyInfo);

        // DEBUG PRINTING - DO NOT USE IN PRODUCTION
        System.out.println("Public Key: " + publicKeyString);
        System.out.println("Encrypted Private Key: " + encryptedPrivateKey);
        System.out.println("Salt: " + Base64.getEncoder().encodeToString(salt));
    }

    /**
     * Decrypts a private key using the provided passphrase and salt.
     *
     * @param encryptedPrivateKeyBase64 The Base64-encoded encrypted private
     *                                  key.
     * @param passphrase                The passphrase used for encryption.
     * @param saltBase64                The salt used for encryption.
     * @return The decrypted PrivateKey object.
     * @throws GeneralSecurityException if an error occurs during decryption.
     */
    public PrivateKey decryptPrivateKey(String encryptedPrivateKeyBase64,
                                        String passphrase, String saltBase64) throws GeneralSecurityException {
        byte[] encryptedPrivateKeyBytes =
                Base64.getDecoder().decode(encryptedPrivateKeyBase64);
        byte[] salt = Base64.getDecoder().decode(saltBase64);

        // The first 16 bytes are the IV and the rest is the encrypted
        // private key
        byte[] iv = Arrays.copyOfRange(encryptedPrivateKeyBytes, 0, MAX_RANGE);
        byte[] encryptedKey = Arrays.copyOfRange(encryptedPrivateKeyBytes,
                MAX_RANGE, encryptedPrivateKeyBytes.length);

        // Derive the AES key from passphrase and salt
        SecretKeyFactory factory = SecretKeyFactory.getInstance(
                "PBKDF2WithHmacSHA256");
        // Use the same NUMBER_ITERATIONS and KEY_LENGTH parameters as during
        // encryption
        KeySpec spec = new PBEKeySpec(passphrase.toCharArray(), salt,
                NUMBER_ITERATIONS,
                KEY_LENGTH);
        SecretKey tmp = factory.generateSecret(spec);
        SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), "AES");

        // Decrypt the private key
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey, new IvParameterSpec(iv));
        byte[] decryptedKeyBytes = cipher.doFinal(encryptedKey);

        // Convert decrypted bytes to PrivateKey
        PKCS8EncodedKeySpec keySpec =
                new PKCS8EncodedKeySpec(decryptedKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePrivate(keySpec);
    }

    /**
     * Signs a timesheet with a private key using RSA encryption.
     *
     * @param timesheet  The timesheet to sign.
     * @param privateKey The private key to use for signing.
     * @return The Base64-encoded signature of the timesheet.
     * @throws Exception If an error occurs during the signing process.
     */
    public String signTimesheet(Timesheet timesheet, PrivateKey privateKey) throws Exception {
        // Convert timesheet data to a string representation
        String timesheetData = timesheet.toString();

        // Compute the SHA-256 hash of the timesheet data
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash =
                digest.digest(timesheetData.getBytes(StandardCharsets.UTF_8));

        // Sign the hash with the private key using RSA
        Signature signatureInstance = Signature.getInstance("SHA256withRSA");
        signatureInstance.initSign(privateKey);
        signatureInstance.update(hash);
        byte[] signatureBytes = signatureInstance.sign();

        // Encode the signature in Base64 to ensure it's a text-friendly format
        return Base64.getEncoder().encodeToString(signatureBytes);
    }

    /**
     * Verifies the signature of a timesheet using a public key.
     *
     * @param timesheet       The timesheet to verify.
     * @param signatureBase64 The Base64-encoded signature of the timesheet.
     * @param publicKey       The public key used for verification.
     * @return true if the signature is valid, false otherwise.
     * @throws Exception if an error occurs during the verification process.
     */
    public boolean verifyTimesheetSignature(Timesheet timesheet,
                                            String signatureBase64,
                                            PublicKey publicKey) throws Exception {
        // Convert timesheet data to a string representation
        String timesheetData = timesheet.toString();

        // Compute the SHA-256 hash of the timesheet data
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash =
                digest.digest(timesheetData.getBytes(StandardCharsets.UTF_8));

        // Decode the Base64-encoded signature
        byte[] signatureBytes = Base64.getDecoder().decode(signatureBase64);

        // Initialize a Signature instance for verification
        Signature signatureInstance = Signature.getInstance("SHA256withRSA");
        signatureInstance.initVerify(publicKey);
        signatureInstance.update(hash);

        // Verify the signature
        return signatureInstance.verify(signatureBytes);
    }
}
