package es.gossan.it.zapi;

public class ZapiCredentialBuilder {

    private Version version;
    private String username;
    private String password;
    private String urlService;

    public ZapiCredentialBuilder() {
    }

    public ZapiCredentialBuilder version(Version version) {
        this.version = version;
        return this;
    }

    public ZapiCredentialBuilder username(String username) {
        this.username = username;
        return this;
    }

    public ZapiCredentialBuilder password(String password) {
        this.password = password;
        return this;
    }

    public ZapiCredentialBuilder urlService(String urlService) {
        this.urlService = urlService;
        return this;
    }

    public ZapiCredential build() {
        return new ZapiCredentialImpl(urlService, version, username, password);
    }
}
