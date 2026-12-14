// Gavin Urba - SNHU CS320 6-1 Project One - 11/30/2026

public class Contact {
    // --- Attributes ---
    private final String ID;
    private String firstName, lastName, phone, address;

    // --- Constructors ---
    public Contact(String ID, String firstName, String lastName, String phone, String address){
        if(ID == null || !ID.matches("^.{1,10}$")){ // Any symbol, must be 1-10 characters long
            throw new IllegalArgumentException("Invalid ID");
        }

        if(firstName == null || !firstName.matches("^[a-zA-Z]{1,10}$")) { // Letters only, must be 1-10 characters long
            throw new IllegalArgumentException("Invalid First Name");
        }

        if(lastName == null || !lastName.matches("^[a-zA-Z]{1,10}$")) { // Letters only, must be 1-10 characters long
            throw new IllegalArgumentException("Invalid Last Name");
        }

        if(phone == null || !phone.matches("^\\d{10}$")) { // Digits only, must be exactly 10 digits long
            throw new IllegalArgumentException("Invalid Phone Number");
        }

        if(address == null || !address.matches("^.{1,30}$")) { // Any symbol, must be 1-30 characters long
            throw new IllegalArgumentException("Invalid Address");
        }

        // Initialize attributes with verified values
        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }


    // --- Methods ---

    public String getID(){ // No setter, ID cannot be updated
        return ID;
    }

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String newFirstName){
        if(newFirstName == null || !newFirstName.matches("^[a-zA-Z]{1,10}$")) {
            throw new IllegalArgumentException("Invalid First Name");
        } else {
            firstName = newFirstName;
        }
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String newLastName){
        if(newLastName == null || !newLastName.matches("^[a-zA-Z]{1,10}$")) {
            throw new IllegalArgumentException("Invalid Last Name");
        } else {
            lastName = newLastName;
        }
    }

    public String getPhone(){
        return phone;
    }

    public void setPhone(String newPhoneNumber){
        if(newPhoneNumber == null || !newPhoneNumber.matches("^\\d{10}$")) {
            throw new IllegalArgumentException("Invalid Last Name");
        } else {
            phone = newPhoneNumber;
        }
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String newAddress){
        if(newAddress == null || !newAddress.matches("^.{1,30}$")) {
            throw new IllegalArgumentException("Invalid Address");
        } else {
            address = newAddress;
        }
    }
}