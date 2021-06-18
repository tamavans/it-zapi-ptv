package es.gossan.it.zapi;

import java.io.IOException;
import java.util.Optional;

import com.google.gson.reflect.TypeToken;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.RequestBody;
import com.squareup.okhttp.Response;

import es.gossan.it.zapi.Constants.ZAPI_HEADER;
import es.gossan.it.zapi.model.ZapiResponse;
import es.gossan.it.zapi.model.security.Credential;

public class ZapiCredentialImpl implements ZapiCredential {

    private CacheCredential cache;

    private JSON json;
    private OkHttpClient client;
    private String username;
    private String passwd;
    private Version version;
    private String urlService;

    public ZapiCredentialImpl(String urlService, Version version, String username, String passwd) {
        client = ConfigureOkHttp.debugConfigure();
        json = new JSON();
        this.urlService = urlService;
        this.version = version;
        this.username = username;
        this.passwd = passwd;
    }

    public Credential credential() throws ZapiDataException {
        Credential credential;
        if (cache == null) {
            credential = createCache();
        } else {
            Optional<Credential> cacheCredential = cache.get();
            if (!cacheCredential.isPresent()) {
                credential = createCache();
            } else {
                credential = cacheCredential.get();
            }
        }
        return credential;
    }

    private Credential createCache() throws ZapiDataException {
        Credential credential = createCredential();
        cache = new CacheCredential(credential);
        return credential;
    }

    private Credential createCredential() throws ZapiDataException {
        Request okRequest = new Request.Builder().addHeader(Constants.HEADER_CONTENT, Constants.APPLICATION_JSON_UTF_8)
                .addHeader(Constants.HEADER_ACCEPT, Constants.APPLICATION_JSON).addHeader(ZAPI_HEADER.usuario.name(), username)
                .addHeader(ZAPI_HEADER.password.name(), passwd)
                .url(new StringBuilder(urlService).append("/").append(version.name()).append("/crear_token").toString()).post(

                        RequestBody.create(Constants.MEDIA_TYPE_JSON, "")

                ).build();

        try {
            Response response = client.newCall(okRequest).execute();
            if (response.isSuccessful()) {
                String bodyString = response.body().string();
                if (bodyString != null && !bodyString.isEmpty()) {
                    ZapiResponse zapiResponse = json.deserialize(bodyString, TypeToken.get(ZapiResponse.class).getType());
                    return new Credential(username, passwd, zapiResponse.getDetalle());
                }
            } else {
                throw new ZapiDataException(response.body().string());
            }
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }

        throw new ZapiDataException("No Credential");

    }

    private class CacheCredential {

        private static final long TIME_EXPIRED = 1000 * 60 * 60; // 1h

        private final Credential credential;
        private final long timeout;

        CacheCredential(Credential credential) {
            this.credential = credential;
            timeout = System.currentTimeMillis() + TIME_EXPIRED;
        }

        Optional<Credential> get() {
            if (System.currentTimeMillis() < timeout)
                return Optional.of(credential);
            return Optional.empty();
        }

    }

}
