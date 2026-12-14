// Gavin Urba - SNHU CS320 6-1 Project One - 11/30/2026

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {
    private ContactService service;

    // --- Utilities ---
    private Contact makeContact(String id) {
        return new Contact(id, "James", "Bond", "1234567890", "85 Albert Embankment");
    }

    // Finds a contact in the contacts list by ID (using a testing method that would be removed in production)
    private Contact find(String id) {
        for (Contact c : service.displayContacts()) {
            if (c.getID().equals(id)) {
                return c;
            }
        }
        return null;
    }

    // Creates a new ContactService contacts array for each test
    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    // addContact
    @Test
    void addContact_AddsContactToArray() {
        Contact c = makeContact("1");
        service.addContact(c);
        ArrayList<Contact> list = service.displayContacts();

        // The array is storing 1 contact
        assertEquals(1, list.size());

        // The array is storing the correct contact
        assertSame(c, list.get(0));
    }

    @Test
    void addContact_CanAddMultipleUniqueContacts() {
        service.addContact(makeContact("1"));
        service.addContact(makeContact("2"));
        service.addContact(makeContact("3"));

        // Array has 3 contacts
        assertEquals(3, service.displayContacts().size());

        // The 3 contacts should have the correct IDs
        assertNotNull(find("1"));
        assertNotNull(find("2"));
        assertNotNull(find("3"));
    }

    @Test
    void addContact_PreventsDuplicateIDs() {
        service.addContact(makeContact("1"));
        service.addContact(makeContact("2"));

        assertThrows(IllegalArgumentException.class, () ->{
            service.addContact(makeContact("1"));
        });

        assertEquals(2, service.displayContacts().size());
    }

    @Test
    void addContact_IDsAre_CaseSensitive() {
        service.addContact(makeContact("abc"));
        service.addContact(makeContact("ABC"));

        assertEquals(2, service.displayContacts().size());
    }


    // removeContact
    @Test
    void removeContact_removesCorrectContact() {
        service.addContact(makeContact("1"));
        service.addContact(makeContact("2"));
        service.addContact(makeContact("3"));

        service.removeContact("2");

        assertEquals(2, service.displayContacts().size());
        assertNull(find("2")); // Null, meaning it has been correctly removed
        assertNotNull(find("1"));
        assertNotNull(find("3"));
    }

    @Test
    void removeContact_irrelevantID_doesNotChangeArray() {
        service.addContact(makeContact("1"));

        // Invalid IDs produce an error message in the console, they do not throw an exception
        assertDoesNotThrow(() -> service.removeContact("999"));
        assertEquals(1, service.displayContacts().size());
    }

    @Test
    void removeContact_RemovingFromEmptyList_doesNotThrowError() {
        // Verify the array of contacts is empty
        assertTrue(service.displayContacts().isEmpty());

        assertDoesNotThrow(() -> service.removeContact("1"));

        assertTrue(service.displayContacts().isEmpty());
    }

    @Test
    void removeContact_IDCanBeReused_AfterRemoval() {
        service.addContact(makeContact("1"));
        service.removeContact("1");

        assertDoesNotThrow(() -> service.addContact(makeContact("1")));
        assertEquals(1, service.displayContacts().size());
    }


    // updateFirstName
    @Test
    void updateFirstName_validName_updatesOnlyFirstName() {
        service.addContact(makeContact("1"));

        service.updateFirstName("1", "Arlington");

        Contact c = find("1");
        assertEquals("Arlington", c.getFirstName());
        assertEquals("Bond", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("85 Albert Embankment", c.getAddress());
    }

    @Test
    void updateFirstName_onlyAffectsTargetContact() {
        service.addContact(makeContact("1"));
        service.addContact(makeContact("2"));

        service.updateFirstName("1", "Arlington");

        assertEquals("Arlington", find("1").getFirstName());
        assertEquals("James", find("2").getFirstName());
    }

    @Test
    void updateFirstName_invalidNames_ShouldThrowIAE() {
        service.addContact(makeContact("1"));
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("1", "007");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("1", null);
        });
    }

    @Test
    void updateFirstName_invalidIDs_ShouldThrowIAE() {
        service.addContact(makeContact("1"));
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName(null, "Arlington");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("12345678910", "Arlington");
        });
    }

    @Test
    void updateFirstName_invalidID_doesNotChangeContact() {
        service.addContact(makeContact("1"));

        assertDoesNotThrow(() -> service.updateFirstName("999", "Arlington"));
        assertEquals("James", find("1").getFirstName());
    }


    // updateLastName
    @Test
    void updateLastName_validName_updatesOnlyLastName() {
        service.addContact(makeContact("1"));

        service.updateLastName("1", "Beech");

        Contact c = find("1");
        assertEquals("Beech", c.getLastName());
        assertEquals("James", c.getFirstName());
    }

    @Test
    void updateLastName_invalidNames_ShouldThrowIAE() {
        service.addContact(makeContact("1"));
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("1", "Old MacDonald");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("1", null);
        });
    }

    @Test
    void updateLastName_invalidIDs_ShouldThrowIAE() {
        service.addContact(makeContact("1"));
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName(null, "Beech");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateLastName("12345678910", "Beech");
        });
    }

    @Test
    void updateLastName_missingContact_doesNotThrowError() {

        // Displays error message in the console, does not throw an error
        assertDoesNotThrow(() -> {
            service.updateLastName("12", "Robins");
        });
    }

    // updatePhoneNumber
    @Test
    void updatePhoneNumber_validNumber_updatesTheContact() {
        service.addContact(makeContact("1"));

        service.updatePhoneNumber("1", "9876543210");

        assertEquals("9876543210", find("1").getPhone());
    }

    @Test
    void updatePhoneNumber_invalidNumber_shouldThrowIAE(){
        Contact c = makeContact("1");
        service.addContact(c);
        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhoneNumber("1", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updatePhoneNumber("1", "This is not a valid phone number");
        });

        assertEquals("1234567890", c.getPhone());
    }

    @Test
    void updatePhoneNumber_missingID_doesNotChangeContactsArray() {
        service.addContact(makeContact("1"));

        assertDoesNotThrow(() -> service.updatePhoneNumber("999", "9876543210"));
        assertEquals("1234567890", find("1").getPhone());
    }


    // updateAddress
    @Test
    void updateAddress_validAddress_updates() {
        service.addContact(makeContact("1"));

        service.updateAddress("1", "433 W Slatewood Dr");

        assertEquals("433 W Slatewood Dr", find("1").getAddress());
    }

    @Test
    void updateAddress_invalidAddress_ShouldThrowIAE() {
        service.addContact(makeContact("1"));

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress("1", "a".repeat(31));
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateAddress("1", null);
        });

        // Address remains unchanged due to errors being thrown
        assertEquals("85 Albert Embankment", find("1").getAddress());
    }

    @Test
    void updateAddress_nonexistentId_doesNotChangeContacts() {
        service.addContact(makeContact("1"));

        assertDoesNotThrow(() -> service.updateAddress("999", "207 Arrowhead Ln Apt 5"));
        assertEquals("85 Albert Embankment", find("1").getAddress()); // Address remains unchanged
    }
}