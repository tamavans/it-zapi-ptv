package es.gossan.it.zapi;

public class ZapiBuilder {

    private String urlService;
    private Version version;
    private ZapiCredential zapiCredential;

    public ZapiBuilder() {
    }

    public ZapiBuilder urlService(String urlService) {
        this.urlService = urlService;
        return this;
    }

    public ZapiBuilder version(Version version) {
        this.version = version;
        return this;
    }

    public ZapiBuilder zapiCredential(ZapiCredential zapiCredential) {
        this.zapiCredential = zapiCredential;
        return this;
    }

    public ZapiService build() {
        return new ZapiServiceImpl(version, urlService, zapiCredential);
    }
}
