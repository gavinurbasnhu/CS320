// Gavin Urba - SNHU CS320 6-1 Project One - 11/30/2026

import java.util.ArrayList;

public class ContactService {
    // --- Attributes ---
    private ArrayList<Contact> contacts; // Array to store Contact objects

    // --- Constructors ---
    public ContactService(){
        contacts = new ArrayList<>();
    }

    // --- Methods ---

    // Add a new Contact object to the array of contacts
    public void addContact(Contact newContact){
        // If no match is found, the ID is unique and the new contact can be added
        if(getContact(newContact.getID()) == null){
            contacts.add(newContact);
        }
        // If a contact is returned, the new contact's ID is NOT unique
        else {
            throw new IllegalArgumentException("Contact ID must be unique.");
        }
    }

    // Remove a contact given an ID
    public void removeContact(String ID){
        Contact matchingContact = getContact(ID);
        if(matchingContact == null){
            System.out.println("A contact with ID: " + ID + " does not exist and cannot be removed.");
        } else {
            contacts.remove(matchingContact);
        }
    }

    // Update a contact's first name by ID
    public void updateFirstName(String ID, String newFirstName){
        // Verify the new first name string
        if(newFirstName == null || !newFirstName.matches("^[a-zA-Z]{1,10}$")) {
            throw new IllegalArgumentException("Invalid First Name");
        }

        Contact matchingContact = getContact(ID);
        if(matchingContact == null){
            System.out.println("Unable to update first name. A contact with ID: " + ID + " does not exist.");
        } else {
            matchingContact.setFirstName(newFirstName);
        }
    }

    // Update a contact's last name by ID
    public void updateLastName(String ID, String newLastName){
        // Verify the new last name string
        if(newLastName == null || !newLastName.matches("^[a-zA-Z]{1,10}$")) {
            throw new IllegalArgumentException("Invalid Last Name");
        }

        Contact matchingContact = getContact(ID);
        if(matchingContact == null){
            System.out.println("Unable to update last name. A contact with ID: " + ID + " does not exist.");
        } else {
            matchingContact.setLastName(newLastName);
        }
    }

    // Update a contact's phone number by ID
    public void updatePhoneNumber(String ID, String newPhone){
        // Verify the new phone number string
        if(newPhone == null || !newPhone.matches("^\\d{10}$")) {
            throw new IllegalArgumentException("Invalid Phone Number");
        }

        Contact matchingContact = getContact(ID);
        if(matchingContact == null){
            System.out.println("Unable to update phone number. A contact with ID: " + ID + " does not exist.");
        } else {
            matchingContact.setPhone(newPhone);
        }
    }

    // Update a contact's phone number by ID
    public void updateAddress(String ID, String newAddress){
        // Verify the new phone number string
        if(newAddress == null || !newAddress.matches("^.{1,30}$")) {
            throw new IllegalArgumentException("Invalid Address");
        }

        Contact matchingContact = getContact(ID);
        if(matchingContact == null){
            System.out.println("Unable to update address. A contact with ID: " + ID + " does not exist.");
        } else {
            matchingContact.setAddress(newAddress);
        }
    }


    // --- Utilities ---

    // Searches the contacts array by ID to find a match, returns the matching Contact object if a match is found
    private Contact getContact(String searchID){
        // Verify the ID parameter prior to searching the array
        if (searchID == null || !searchID.matches("^.{1,10}$")){
            throw new IllegalArgumentException("Invalid ID format.");
        }

        for(Contact contact : contacts){
            if(contact.getID().equals(searchID)){ // Case-sensitive
                return contact; // Return the matching Contact object
            }
        }
        return null; // No contact matched the provided ID
    }


// ================================== For Testing Only ==================================
    public ArrayList<Contact> displayContacts(){
        return contacts;
    }
}