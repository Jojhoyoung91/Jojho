package inventory;

public class Customer {
    private Integer customerid;
    private String firstName;
    private String lastName;
    private String birthday;
    private String phoneNumber;



    public Customer(Integer customerid,String firstName,String lastName, String birthday, String phoneNumber) {
        this.customerid = customerid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthday = birthday;
        this.phoneNumber = phoneNumber;
    }

    public Integer getCustomerid() {
        return customerid;
    }
    // poss. create an age calculator//
    public String getBirthday() {
    	return birthday;
    }

    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public String getPhoneNumber() {
    	return phoneNumber;
    }
    
    public void  setBirthday(String birthday) {
    	this.birthday = birthday;
    }
    
    public void setPhoneNumber(String phoneNumber) {
    	this.phoneNumber = phoneNumber;
    }

    public String toString() {
        return customerid +  " | " + firstName + " | " + lastName + " | " + birthday +" | " + phoneNumber + "|";
    }
}