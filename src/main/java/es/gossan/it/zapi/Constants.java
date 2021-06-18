package es.gossan.it.zapi;

import com.squareup.okhttp.MediaType;

public class Constants {

    public enum ZAPI_HEADER {
        usuario, user, password, token
    };

    public static final String APPLICATION_JSON_UTF_8 = "application/json; charset=utf-8";
    public static final String APPLICATION_JSON = "application/json";
    public static final String HEADER_ACCEPT = "Accept";
    public static final String HEADER_CONTENT = "Content-Type";
    public static final MediaType MEDIA_TYPE_JSON = MediaType.parse(APPLICATION_JSON_UTF_8);

}
