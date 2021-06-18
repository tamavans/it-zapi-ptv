package es.gossan.it.zapi;

import es.gossan.it.zapi.model.security.Credential;

public interface ZapiCredential {

    Credential credential() throws ZapiDataException;
}
