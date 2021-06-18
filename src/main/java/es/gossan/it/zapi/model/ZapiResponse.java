package es.gossan.it.zapi.model;

public class ZapiResponse {
    private String status;
    private String detalle;

    public ZapiResponse() {
    }

    public ZapiResponse(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

}
