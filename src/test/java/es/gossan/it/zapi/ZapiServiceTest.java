package es.gossan.it.zapi;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.Optional;

import org.junit.Before;

import es.gossan.it.zapi.model.Packages;
import es.gossan.it.zapi.model.ResponseContracts;
import es.gossan.it.zapi.model.ResponseRegion;
import es.gossan.it.zapi.model.security.Credential;

public class ZapiServiceTest {

    private ZapiService service = null;

    @Before
    public void setUp() {
        service = new ZapiBuilder().urlService("http://212.225.223.78:8002/zapi").version(Version.v1)
                .zapiCredential(new DummyCredentialImpl(new Credential("A14085427", "NAhldihQ", "tV9mOawRoR3fLya"))).build();
    }

    // @Test
    public void contratos() throws ZapiDataException {

        Optional<ResponseContracts.Detalle> contracts = service.contracts();
        assertTrue(contracts.isPresent());
        assertNotNull(contracts.get());
        assertNotNull(contracts.get().getContrato());
        assertFalse(contracts.get().getContrato().isEmpty());
    }

    // @Test
    public void regions() throws ZapiDataException {

        Optional<ResponseContracts.Detalle> contracts = service.contracts();

        Optional<ResponseRegion.Detalle> regions = service.region(contracts.get().getContrato().get(0).getContrato());
        assertTrue(regions.isPresent());
        assertNotNull(regions.get());
        assertNotNull(regions.get().getRegiones());
        assertFalse(regions.get().getRegiones().isEmpty());
    }

    // @Test
    public void packages() throws ZapiDataException {

        Optional<ResponseContracts.Detalle> contracts = service.contracts();

        Optional<Packages.Detalle> packages = service.packages(contracts.get().getContrato().get(0).getContrato());
        assertTrue(packages.isPresent());
        assertNotNull(packages.get());
        assertNotNull(packages.get().getPaquetes());
        assertFalse(packages.get().getPaquetes().isEmpty());

    }
}
