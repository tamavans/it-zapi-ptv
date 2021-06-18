package es.gossan.it.zapi.model.security;

public class Credential {

    private String user;
    private String passwd;

    public Credential() {
    }

    public Credential(String user, String passwd, String token) {
        super();
        this.user = user;
        this.passwd = passwd;
        this.token = token;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    private String token;

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
