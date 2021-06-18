package es.gossan.it.zapi;

import org.junit.Test;

import es.gossan.it.zapi.model.security.Credential;

public class ZapiTest {

    @Test
    public void test() {
        try {
            Credential credential = new ZapiCredentialBuilder().password("NAhldihQ").username("A14085427")
                    .urlService("http://212.225.223.78:8002/zapi").version(Version.v1).build().credential();
            System.out.println(credential.getToken());
        } catch (ZapiDataException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }
}
