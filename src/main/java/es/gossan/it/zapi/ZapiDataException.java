package es.gossan.it.zapi;

public class ZapiDataException extends Exception {

    /**
     * 
     */
    private static final long serialVersionUID = 5280942416950458899L;

    public ZapiDataException() {
    }

    public ZapiDataException(String message, Throwable th) {
        super(message, th);
    }

    public ZapiDataException(String message) {
        super(message);
    }

}
