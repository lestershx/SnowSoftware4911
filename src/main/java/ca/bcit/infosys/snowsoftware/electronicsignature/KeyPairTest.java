package ca.bcit.infosys.snowsoftware.electronicsignature;

import java.nio.charset.StandardCharsets;
import java.security.*;

/**
 * The KeyPairTest class is used to test the RSA key pair generation, signing, and verification process.
 * @author Amedeo Romano
 * @version 1.0
 */
public class KeyPairTest {

    /**
     * Tests the RSA key pair generation, signing, and verification process.
     * @return boolean indicating whether the signature verification succeeded.
     */
    public static boolean testRsaKeyPairSignature() {
        try {
            // Generate a new RSA key pair
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
            keyGen.initialize(2048);
            KeyPair keyPair = keyGen.generateKeyPair();
            PrivateKey privateKey = keyPair.getPrivate();
            PublicKey publicKey = keyPair.getPublic();

            // Sign some test data with the private key
            Signature signature = Signature.getInstance("SHA256withRSA");
            byte[] message = "Test message".getBytes(StandardCharsets.UTF_8);
            signature.initSign(privateKey);
            signature.update(message);
            byte[] digitalSignature = signature.sign();

            // Verify the signature with the public key
            signature.initVerify(publicKey);
            signature.update(message);
            return signature.verify(digitalSignature);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
