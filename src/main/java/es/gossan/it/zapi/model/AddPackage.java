package es.gossan.it.zapi.model;

public class AddPackage {

    private String contract;
    private String subscriberCode;
    private String code;
    private String type;

    public AddPackage() {
    }

    public AddPackage(String contract, String subscriberCode, String code, String type) {
        super();
        this.contract = contract;
        this.subscriberCode = subscriberCode;
        this.code = code;
        this.type = type;
    }

    public String getContract() {
        return contract;
    }

    public void setContract(String contract) {
        this.contract = contract;
    }

    public String getSubscriberCode() {
        return subscriberCode;
    }

    public void setSubscriberCode(String subscriberCode) {
        this.subscriberCode = subscriberCode;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
