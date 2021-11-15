package es.gossan.it.zapi;

import java.io.IOException;
import java.util.Optional;

import com.google.gson.reflect.TypeToken;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Request.Builder;
import com.squareup.okhttp.RequestBody;
import com.squareup.okhttp.Response;

import es.gossan.it.zapi.Constants.ZAPI_HEADER;
import es.gossan.it.zapi.model.AddPackage;
import es.gossan.it.zapi.model.CreateCustomer;
import es.gossan.it.zapi.model.CreateSubscriber;
import es.gossan.it.zapi.model.DeleteSubscriber;
import es.gossan.it.zapi.model.DeviceConfig;
import es.gossan.it.zapi.model.Packages;
import es.gossan.it.zapi.model.ResponseContracts;
import es.gossan.it.zapi.model.ResponseRegion;
import es.gossan.it.zapi.model.ResponseSubscriber;
import es.gossan.it.zapi.model.ZapiResponse;
import es.gossan.it.zapi.model.security.Credential;

public class ZapiServiceImpl implements ZapiService {

    private static final String FORMAT_ERROR_MSG = "Code %s : %s";
    private ZapiCredential zapiCredential;
    private String urlBaseApiService;
    private JSON json;
    private OkHttpClient client;
    private Version version;

    public ZapiServiceImpl(Version version, String url, ZapiCredential zapiCredential) {
        this.zapiCredential = zapiCredential;
        this.version = version;
        this.urlBaseApiService = url;
        json = new JSON();
        client = ConfigureOkHttp.debugConfigure();
    }

    public Optional<ResponseRegion.Detalle> region(String contract) throws ZapiDataException {
        Request okRequest = buildRequest(String.format("obtener_regiones/%s", contract)).build();
        try {
            Response response = client.newCall(okRequest).execute();
            if (response.isSuccessful()) {
                String bodyString = response.body().string();
                if (bodyString != null && !bodyString.isEmpty()) {
                    ResponseRegion responseRegion = json.deserialize(bodyString, TypeToken.get(ResponseRegion.class).getType());
                    if (ZapiService.STATUS_SUCCESS.equalsIgnoreCase(responseRegion.getStatus())) {
                        return Optional.of(responseRegion.getDetalle());
                    } else {
                        throw new ZapiDataException(String.format(FORMAT_ERROR_MSG, responseRegion.getStatus(),
                                responseRegion.getTextoStatus() + " - " + responseRegion.getDetalle()));
                    }
                }

            } else {
                throw createExceptionForFailRequest(response);
            }
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
        return Optional.empty();

    }

    public Optional<ResponseContracts.Detalle> contracts() throws ZapiDataException {
        Credential credential = zapiCredential.credential();
        Request okRequest = buildRequest("obtener_contratos/" + credential.getUser()).addHeader(ZAPI_HEADER.password.name(), credential.getPasswd())
                .build();
        try {
            Response response = client.newCall(okRequest).execute();
            if (response.isSuccessful()) {
                String bodyString = response.body().string();
                if (bodyString != null && !bodyString.isEmpty()) {
                    ResponseContracts responseContracts = (ResponseContracts) json.deserialize(bodyString,
                            TypeToken.get(ResponseContracts.class).getType());
                    if (ZapiService.STATUS_SUCCESS.equalsIgnoreCase(responseContracts.getStatus())) {
                        return Optional.of(responseContracts.getDetalle());
                    } else {
                        throw new ZapiDataException(String.format(FORMAT_ERROR_MSG, responseContracts.getStatus(),
                                responseContracts.getTextoStatus() + " - " + responseContracts.getDetalle()));
                    }
                }
            } else {
                throw createExceptionForFailRequest(response);
            }
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
        return Optional.empty();
    }

    public Optional<Packages.Detalle> packages(String contract) throws ZapiDataException {
        Credential credential = zapiCredential.credential();
        Request okRequest = buildRequest(String.format("obtener_subscripciones/%s/%s", credential.getUser(), contract)).build();
        try {
            Response response = client.newCall(okRequest).execute();
            if (response.isSuccessful()) {
                String bodyString = response.body().string();
                if (bodyString != null && !bodyString.isEmpty()) {
                    Packages responsePackages = json.deserialize(bodyString, TypeToken.get(Packages.class).getType());
                    if (ZapiService.STATUS_SUCCESS.equalsIgnoreCase(responsePackages.getStatus())) {
                        return Optional.of(responsePackages.getDetalle());
                    } else {
                        throw new ZapiDataException(String.format(FORMAT_ERROR_MSG, responsePackages.getStatus(),
                                responsePackages.getTextoStatus() + " - " + responsePackages.getDetalle()));
                    }
                }
            } else {
                throw createExceptionForFailRequest(response);
            }
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
        return Optional.empty();
    }

    public Optional<String> createCustomer(CreateCustomer customer) throws ZapiDataException {
        Request okRequest = buildRequest("crear_cliente").post(RequestBody.create(Constants.MEDIA_TYPE_JSON, json.serialize(customer))).build();
        try {
            Response response = client.newCall(okRequest).execute();
            Optional<ZapiResponse> zapiResponse = checkZapiResponse(response);
            if (zapiResponse.isPresent())
                return Optional.of(zapiResponse.get().getDetalle());
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
        return Optional.empty();
    }

    public Optional<ResponseSubscriber.Detalle> createSubscriber(CreateSubscriber subscriber) throws ZapiDataException {
        Request okRequest = buildRequest("crear_subscriber").post(RequestBody.create(Constants.MEDIA_TYPE_JSON, json.serialize(subscriber))).build();
        try {
            Response response = client.newCall(okRequest).execute();
            if (response.isSuccessful()) {
                String bodyString = response.body().string();
                if (bodyString != null && !bodyString.isEmpty()) {
                    ResponseSubscriber responseSubscriber = json.deserialize(bodyString, TypeToken.get(ResponseSubscriber.class).getType());
                    if (ZapiService.STATUS_SUCCESS.equalsIgnoreCase(responseSubscriber.getStatus())) {
                        return Optional.of(responseSubscriber.getDetalle());
                    } else {
                        throw new ZapiDataException(String.format(FORMAT_ERROR_MSG, responseSubscriber.getStatus(),
                                responseSubscriber.getTextoStatus() + " - " + responseSubscriber.getDetalle()));
                    }
                }
            } else {
                throw createExceptionForFailRequest(response);
            }
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
        return Optional.empty();
    }

    public void deleteSubscriber(DeleteSubscriber deleteSusbscriber) throws ZapiDataException {
        Request okRequest = buildRequest(
                String.format("eliminar_subscriber/%s/%s", deleteSusbscriber.getContratct(), deleteSusbscriber.getSubscriberCode())).delete().build();
        try {
            Response response = client.newCall(okRequest).execute();
            checkZapiResponse(response);
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
    }

    public void addPackage(AddPackage addPackage) throws ZapiDataException {
        Request okRequest = buildRequest(String.format("crear_subscripcion/%s/%s/%s/%s", addPackage.getContract(), addPackage.getSubscriberCode(),
                addPackage.getType(), addPackage.getCode())).post(RequestBody.create(null, new byte[0])).build();
        try {
            Response response = client.newCall(okRequest).execute();
            checkZapiResponse(response);
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
    }

    public void createDevice(DeviceConfig deviceConfig) throws ZapiDataException {
        Request okRequest = buildRequest(
                String.format("crear_dispositivo/%s/%s/%s", deviceConfig.getContract(), deviceConfig.getSubscriberCode(), deviceConfig.getDeviceId()))
                        .post(RequestBody.create(null, new byte[0])).build();
        try {
            Response response = client.newCall(okRequest).execute();
            checkZapiResponse(response);
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
    }

    public void deleteDevice(DeviceConfig deviceConfig) throws ZapiDataException {
        Request okRequest = buildRequest(String.format("eliminar_dispositivo/%s/%s/%s", deviceConfig.getContract(), deviceConfig.getSubscriberCode(),
                deviceConfig.getDeviceId())).delete().build();
        try {
            Response response = client.newCall(okRequest).execute();
            checkZapiResponse(response);
        } catch (IOException ioe) {
            throw new ZapiDataException(ioe.getMessage(), ioe);
        }
    }

    private Builder buildRequest(String url) throws ZapiDataException {
        Credential credential = zapiCredential.credential();
        return new Request.Builder().addHeader(Constants.HEADER_CONTENT, Constants.APPLICATION_JSON_UTF_8)
                .addHeader(Constants.HEADER_ACCEPT, Constants.APPLICATION_JSON).addHeader(ZAPI_HEADER.user.name(), credential.getUser())
                .addHeader(ZAPI_HEADER.token.name(), credential.getToken())
                .url(new StringBuilder(urlBaseApiService).append("/").append(version.name()).append("/").append(url).toString());
    }

    private Optional<ZapiResponse> checkZapiResponse(Response response) throws IOException, ZapiDataException {
        if (response.isSuccessful()) {
            String bodyString = response.body().string();
            if (bodyString != null && !bodyString.isEmpty()) {
                ZapiResponse zapiResponse = json.deserialize(bodyString, TypeToken.get(ZapiResponse.class).getType());
                if (!ZapiService.STATUS_SUCCESS.equalsIgnoreCase(zapiResponse.getStatus())) {
                    throw new ZapiDataException(String.format(FORMAT_ERROR_MSG, zapiResponse.getStatus(), zapiResponse.getDetalle()));
                }
                return Optional.of(zapiResponse);
            }
        } else {
            throw createExceptionForFailRequest(response);
        }
        return Optional.empty();
    }

    private ZapiDataException createExceptionForFailRequest(Response response) throws IOException {
        return new ZapiDataException(String.format("Code %d : %s", response.code(), response.body().string()));
    }
}
