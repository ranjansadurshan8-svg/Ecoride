package ecoride.ui;

public class CustomerData {

    private String customerId;
    private String nicOrPassport;
    private String name;
    private String contactNo;
    private String email;

    public CustomerData(String customerId, String nicOrPassport,
                        String name, String contactNo, String email) {
        this.customerId = customerId;
        this.nicOrPassport = nicOrPassport;
        this.name = name;
        this.contactNo = contactNo;
        this.email = email;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getNicOrPassport() {
        return nicOrPassport;
    }

    public void setNicOrPassport(String nicOrPassport) {
        this.nicOrPassport = nicOrPassport;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}