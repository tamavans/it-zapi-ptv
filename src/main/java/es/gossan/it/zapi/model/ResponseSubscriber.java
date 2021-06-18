package es.gossan.it.zapi.model;

public class ResponseSubscriber {

    private String status;
    private String textoStatus;
    private Detalle detalle;

    static public class Detalle {
        private Subscriber suscriber;

        public Subscriber getSuscriber() {
            return suscriber;
        }

        public void setSuscriber(Subscriber suscriber) {
            this.suscriber = suscriber;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("class ");
            sb.append(this.getClass().getName());
            sb.append(" {\n");
            sb.append("    suscriber: ").append(toIndentedString(suscriber)).append("\n");
            sb.append("}");
            return sb.toString();
        }

        /**
         * Convert the given object to string with each line indented by 4 spaces (except the first line).
         */
        private String toIndentedString(Object o) {
            if (o == null) {
                return "null";
            }
            return o.toString().replace("\n", "\n    ");
        }
    }

    static public class Subscriber {
        private String peticion;
        private String usuario;
        private String password;

        public String getPeticion() {
            return peticion;
        }

        public void setPeticion(String peticion) {
            this.peticion = peticion;
        }

        public String getUsuario() {
            return usuario;
        }

        public void setUsuario(String usuario) {
            this.usuario = usuario;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("class ");
            sb.append(this.getClass().getName());
            sb.append(" {\n");
            sb.append("    peticion: ").append(toIndentedString(peticion)).append("\n");
            sb.append("    usuario: ").append(toIndentedString(usuario)).append("\n");
            sb.append("    password: ").append(toIndentedString(password)).append("\n");
            sb.append("}");
            return sb.toString();
        }

        /**
         * Convert the given object to string with each line indented by 4 spaces (except the first line).
         */
        private String toIndentedString(Object o) {
            if (o == null) {
                return "null";
            }
            return o.toString().replace("\n", "\n    ");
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
