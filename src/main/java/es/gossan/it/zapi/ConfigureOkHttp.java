package es.gossan.it.zapi;

import java.util.concurrent.TimeUnit;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.logging.HttpLoggingInterceptor;
import com.squareup.okhttp.logging.HttpLoggingInterceptor.Level;

public class ConfigureOkHttp {

    private static final Logger LOGGER = LogManager.getLogger(ConfigureOkHttp.class);

    public static OkHttpClient defaultConfigure() {
        return new OkHttpClient();
    }

    public static OkHttpClient debugConfigure() {
        OkHttpClient httpClient = new OkHttpClient();
        setDebugging(httpClient);
        setConnectTimeout(httpClient, 600000);
        setReadTimeout(httpClient, 600000);
        setWriteTimeout(httpClient, 600000);
        return httpClient;
    }

    private static void setDebugging(OkHttpClient httpClient) {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor(LOGGER::info);
        loggingInterceptor.setLevel(Level.BODY);
        httpClient.interceptors().add(loggingInterceptor);
    }

    public static void setConnectTimeout(OkHttpClient httpClient, int connectionTimeout) {
        httpClient.setConnectTimeout(connectionTimeout, TimeUnit.MILLISECONDS);
    }

    public static void setReadTimeout(OkHttpClient httpClient, int readTimeout) {
        httpClient.setReadTimeout(readTimeout, TimeUnit.MILLISECONDS);
    }

    public static void setWriteTimeout(OkHttpClient httpClient, int writeTimeout) {
        httpClient.setWriteTimeout(writeTimeout, TimeUnit.MILLISECONDS);
    }
}
