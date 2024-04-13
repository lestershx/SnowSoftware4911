package ca.bcit.infosys.snowsoftware.electronicsignature;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

/**
 * Utility class for converting Base64-encoded String representations of
 * public keys
 * into PublicKey objects.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("PublicKeyUtils")
@RequestScoped
public class PublicKeyUtils {

    /**
     * Converts a Base64-encoded String representation of a public key
     * into a PublicKey object.
     *
     * @param publicKeyStr the Base64-encoded String representation of the
     *                     public key.
     * @return the PublicKey object.
     * @throws Exception if an error occurs during the conversion.
     */
    public static PublicKey convertStringToPublicKey(String publicKeyStr) 
        throws Exception {
        byte[] publicBytes = Base64.getDecoder().decode(publicKeyStr);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePublic(keySpec);
    }
}
