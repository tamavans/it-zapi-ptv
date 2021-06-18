package es.gossan.it.zapi;

import java.util.Optional;

import es.gossan.it.zapi.model.AddPackage;
import es.gossan.it.zapi.model.CreateCustomer;
import es.gossan.it.zapi.model.CreateSubscriber;
import es.gossan.it.zapi.model.DeleteSubscriber;
import es.gossan.it.zapi.model.DeviceConfig;
import es.gossan.it.zapi.model.Packages;
import es.gossan.it.zapi.model.ResponseContracts;
import es.gossan.it.zapi.model.ResponseRegion;
import es.gossan.it.zapi.model.ResponseSubscriber;

public interface ZapiService {

    public static final String STATUS_SUCCESS = "OK";

    //

    Optional<ResponseContracts.Detalle> contracts() throws ZapiDataException;

    Optional<ResponseRegion.Detalle> region(String contract) throws ZapiDataException;

    Optional<Packages.Detalle> packages(String contract) throws ZapiDataException;

    //

    Optional<String> createCustomer(CreateCustomer customer) throws ZapiDataException;

    Optional<ResponseSubscriber.Detalle> createSubscriber(CreateSubscriber subscriber) throws ZapiDataException;

    void deleteSubscriber(DeleteSubscriber deleteSusbscriber) throws ZapiDataException;

    void addPackage(AddPackage addPackage) throws ZapiDataException;

    void createDevice(DeviceConfig deviceConfig) throws ZapiDataException;

    void deleteDevice(DeviceConfig deviceConfig) throws ZapiDataException;
}
