
package model;

public class Customer {
    private String customerId;
    private String fullName;
    private String address;
    private String citizenId;
    private String email;
    private String phoneNumber;
    public Customer(){
        super();
    }
    public Customer(String customerId, String fullName, String address, String citizenId){
        setCustomerId(customerId);
        setFullName(fullName);
        setAddress(address);
        setCitizenId(citizenId);
    }
    public void setCustomerId(String customerId){
        if(customerId == null || customerId.trim().isEmpty()){
            System.out.println("Lỗi: Mã khách hàng không được để trống!");
            return;
        }
        this.customerId = customerId.trim();
    
    }
    public void setFullName(String fullName){
        if(fullName == null || fullName.trim().isEmpty()){
            System.out.println("Lỗi: Tên khách hàng không được để trống!");
            return;

        }
        this.fullName = fullName;
    }
    public void setAddress(String address){
        if(address == null || address.trim().isEmpty()){
            System.out.println("Lỗi: Địa chỉ không được để trống!");
            return;
        }
        this.address = address;
    }
    public void setCitizenId(String citizenId){
        if(citizenId == null || citizenId.trim().isEmpty()){
            System.out.println("Lỗi: CMND/CCCD không được để trống!");
            return;
        }
        this.citizenId = citizenId;
    } 
    public String getCustomerId(){
        return this.customerId;
    }
    public String getFullName(){
        return this.fullName;
    }
    public String getAddress(){
        return this.address;
    }
    public String getCitizenId(){
        return this.citizenId;
    }
    public String getName() {
        return this.fullName;
    }
    public String getEmail() {
        return this.email;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }
    public void setName(String name) {
        setFullName(name);
    }
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Error: Email cannot be empty!");
            return;
        }
        this.email = email.trim();
    }
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            System.out.println("Error: Phone number cannot be empty!");
            return;
        }
        this.phoneNumber = phoneNumber.trim();
    }
    public void displayInfo(){
        System.out.println("--------------------");
        System.out.println("CustomerId: " + this.customerId);
        System.out.println("FullName: " + this.fullName);
        System.out.println("Address: " + this.address);
        System.out.println("CitizenId: " + this.citizenId);
    }
}
