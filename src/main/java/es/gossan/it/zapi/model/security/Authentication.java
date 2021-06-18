package es.gossan.it.zapi.model.security;

public class Authentication {

    private String urlService;
    private String username;
    private String passwd;

    public Authentication(String urlService, String username, String passwd) {
        super();
        this.urlService = urlService;
        this.username = username;
        this.passwd = passwd;
    }

    public Authentication() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public String getUrlService() {
        return urlService;
    }

    public void setUrlService(String urlService) {
        this.urlService = urlService;
    }

}
