package ca.bcit.infosys.snowsoftware.electronicsignature;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class EncryptionPassphraseSetup {

    private String passphrase;

    private String confirmPassphrase;

}
