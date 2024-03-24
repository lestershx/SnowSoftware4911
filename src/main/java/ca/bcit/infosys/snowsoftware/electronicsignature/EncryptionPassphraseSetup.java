package ca.bcit.infosys.snowsoftware.electronicsignature;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

/**
 * This class represents the setup for an encryption passphrase.
 *
 * @author Amedeo Romano
 * @version 1.0
 */
@Named("EncryptionPassphraseSetup")
@RequestScoped
public class EncryptionPassphraseSetup {

    /**
     * This variable represents an encryption passphrase.
     */
    private String passphrase;

    /**
     * This variable represents a confirmation of the encryption passphrase.
     */
    private String confirmPassphrase;

}
