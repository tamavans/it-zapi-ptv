package es.gossan.it.zapi.model;

import java.util.List;

public class Packages {
    private String status;
    private String textoStatus;
    private Detalle detalle;

    public static class Detalle {
        private List<PackageDetail> paquetes;

        public List<PackageDetail> getPaquetes() {
            return paquetes;
        }

        public void setPaquetes(List<PackageDetail> paquetes) {
            this.paquetes = paquetes;
        }
    }

    public static class PackageDetail {
        private String tipo;
        private String codigo;
        private String descripcion;

        public String getTipo() {
            return tipo;
        }

        public void setTipo(String tipo) {
            this.tipo = tipo;
        }

        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        public String getDescripcion() {
            return descripcion;
        }

        public void setDescripcion(String descripcion) {
            this.descripcion = descripcion;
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
