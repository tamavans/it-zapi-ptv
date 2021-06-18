package es.gossan.it.zapi.model;

import java.util.List;

public class ResponseRegion {

    private String status;
    private String textoStatus;
    private Detalle detalle;

    public static class Detalle {
        private List<Region> regiones;

        public List<Region> getRegiones() {
            return regiones;
        }

        public void setRegiones(List<Region> regiones) {
            this.regiones = regiones;
        }
    }

    public static class Region {
        private String referencia;
        private String region;
        private String name;

        public String getReferencia() {
            return referencia;
        }

        public void setReferencia(String referencia) {
            this.referencia = referencia;
        }

        public String getRegion() {
            return region;
        }

        public void setRegion(String region) {
            this.region = region;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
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
