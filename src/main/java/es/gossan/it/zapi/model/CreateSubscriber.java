package es.gossan.it.zapi.model;

public class CreateSubscriber {

    private String contrato;
    private String cuarto;
    private String tarjetaNumero;
    private String tarjetaMesCaducidad;
    private String tarjetaAnyoCaducidad;
    private String tarjetaCvv;
    private String region;

    public String getContrato() {
        return contrato;
    }

    public void setContrato(String contrato) {
        this.contrato = contrato;
    }

    public String getCuarto() {
        return cuarto;
    }

    public void setCuarto(String cuarto) {
        this.cuarto = cuarto;
    }

    public String getTarjetaNumero() {
        return tarjetaNumero;
    }

    public void setTarjetaNumero(String tarjetaNumero) {
        this.tarjetaNumero = tarjetaNumero;
    }

    public String getTarjetaMesCaducidad() {
        return tarjetaMesCaducidad;
    }

    public void setTarjetaMesCaducidad(String tarjetaMesCaducidad) {
        this.tarjetaMesCaducidad = tarjetaMesCaducidad;
    }

    public String getTarjetaAnyoCaducidad() {
        return tarjetaAnyoCaducidad;
    }

    public void setTarjetaAnyoCaducidad(String tarjetaAnyoCaducidad) {
        this.tarjetaAnyoCaducidad = tarjetaAnyoCaducidad;
    }

    public String getTarjetaCvv() {
        return tarjetaCvv;
    }

    public void setTarjetaCvv(String tarjetaCvv) {
        this.tarjetaCvv = tarjetaCvv;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}
