package es.gossan.it.zapi;

import es.gossan.it.zapi.model.security.Credential;

public class DummyCredentialImpl implements ZapiCredential {

    private Credential credential;

    public DummyCredentialImpl(Credential credential) {
        this.credential = credential;
    }

    public Credential credential() throws ZapiDataException {
        return credential;
    }

}
