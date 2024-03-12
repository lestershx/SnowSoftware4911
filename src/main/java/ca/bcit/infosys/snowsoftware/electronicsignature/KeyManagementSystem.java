package ca.bcit.infosys.snowsoftware.electronicsignature;

import ca.bcit.infosys.snowsoftware.access.publickey.PublicKeyInfoEntityManager;
import ca.bcit.infosys.snowsoftware.bean.employee.EmployeeData;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import ca.bcit.infosys.snowsoftware.model.publickey.PublicKeyInfo;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import javax.crypto.*;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.*;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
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
     * The NUMBER_OF_BYTES_IN_SALT variable represents the number of bytes
     * in the salt used for cryptographic operations.
     * The default value is 16.
     */
    private static int NUMBER_OF_BYTES_IN_SALT = 16;

    /**
     * Generates a random salt as a byte array using SecureRandom.
     *
     * @return a randomly generated salt as a byte array
     */
    public byte[] generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[NUMBER_OF_BYTES_IN_SALT];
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
        keyGen.initialize(2048);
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
                                    byte[] salt) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        // Convert the private key to a byte array
        byte[] privateKeyBytes = privateKey.getEncoded();

        // Derive a secret key from the passphrase and salt
        SecretKeyFactory factory = SecretKeyFactory.getInstance(
                "PBKDF2WithHmacSHA256");
        KeySpec spec = new PBEKeySpec(passphrase.toCharArray(), salt, 65536,
                256); // 65536 iterations
        SecretKey tmp = factory.generateSecret(spec);
        SecretKeySpec secretKey = new SecretKeySpec(tmp.getEncoded(), "AES");

        // Encrypt the private key
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedPrivateKeyBytes = cipher.doFinal(privateKeyBytes);

        // Return the Base64-encoded encrypted private key
        return Base64.getEncoder().encodeToString(encryptedPrivateKeyBytes);
    }

    /**
     * Creates and stores cryptographic materials for a user.
     *
     * @param passphrase the passphrase used for encryption and decryption
     * @throws Exception if an error occurs during the creation and storage
     * of cryptographic materials
     */
    @Transactional
    public void createUserCryptoMaterials(Employee employee, String passphrase) throws Exception {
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

        // Persist the PublicKeyInfo object in the database
        publicKeyInfoEntityManager.persist(publicKeyInfo);

        // DEBUG PRINTING - DO NOT USE IN PRODUCTION
        System.out.println("Public Key: " + publicKeyString);
        System.out.println("Encrypted Private Key: " + encryptedPrivateKey);
        System.out.println("Salt: " + Base64.getEncoder().encodeToString(salt));
    }
}
