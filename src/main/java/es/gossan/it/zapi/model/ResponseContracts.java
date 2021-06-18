package es.gossan.it.zapi.model;

import java.util.List;

public class ResponseContracts {

    private String status;
    private String textoStatus;
    private Detalle detalle;

    public static class Detalle {
        private List<Contracts> contrato;

        public List<Contracts> getContrato() {
            return contrato;
        }

        public void setContrato(List<Contracts> contrato) {
            this.contrato = contrato;
        }
    }

    public static class Contracts {

        private String tercero;
        private String cttprv;
        private String contrato;
        private String localidad;

        public String getTercero() {
            return tercero;
        }

        public void setTercero(String tercero) {
            this.tercero = tercero;
        }

        public String getCttprv() {
            return cttprv;
        }

        public void setCttprv(String cttprv) {
            this.cttprv = cttprv;
        }

        public String getContrato() {
            return contrato;
        }

        public void setContrato(String contrato) {
            this.contrato = contrato;
        }

        public String getLocalidad() {
            return localidad;
        }

        public void setLocalidad(String localidad) {
            this.localidad = localidad;
        }

    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTextoStatus() {
        return textoStatus;
    }

    public void setTextoStatus(String textoStatus) {
        this.textoStatus = textoStatus;
    }

    public Detalle getDetalle() {
        return detalle;
    }

    public void setDetalle(Detalle detalle) {
        this.detalle = detalle;
    }

}
