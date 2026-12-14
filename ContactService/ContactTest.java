// Gavin Urba - SNHU CS320 6-1 Project One - 11/30/2026

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactTest {

    // ID
    @Test
    void long_ID_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("abcdefghikl", "Chloe", "Faye", "1234567890", "301 W 88th St");
        });
    }

    @Test
    void empty_ID_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("", "Lucy", "Boxer", "1234567890", "13 Berwick St, London, UK");
        });
    }

    @Test
    void null_ID_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact(null, "Preston", "Sherman", "1234567890", "23A Moreton Terrace");
        });
    }

    // First Name
    @Test
    void long_FirstName_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("0001", "Charles-Alexander", "Severs", "1234567890", "25 Hosier Ln");
        });
    }

    @Test
    void empty_FirstName_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("0001", "", "Severs", "1234567890", "25 Hosier Ln");
        });
    }

    @Test
    void null_FirstName_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("0001", null, "Severs", "1234567890", "25 Hosier Ln");
        });
    }

    @Test
    void invalid_FirstName_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("0001", "J4ck5on", "Severs", "1234567890", "25 Hosier Ln");
        });
    }

    // Last Name
    @Test
    void long_LastName_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("5831", "Lucy", "Hamilton-Smith", "1234567890", "13 Berwick St, London, UK");
        });
    }

    @Test
    void empty_LastName_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("5831", "Lucy", "", "1234567890", "13 Berwick St, London, UK");
        });
    }

    @Test
    void null_LastName_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("5831", "Lucy", null, "1234567890", "13 Berwick St, London, UK");
        });
    }

    @Test
    void invalid_LastNameShould_ThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("5831", "Lucy", "Hello World!", "1234567890", "13 Berwick St, London, UK");
        });
    }

    // Phone number
    @Test
    void long_PhoneNumber_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("78314", "Ryan", "Holmes", "1234567899001402", "44 Worship St");
        });
    }

    @Test
    void empty_PhoneNumber_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("78314", "Ryan", "Holmes", null, "44 Worship St");
        });
    }

    @Test
    void null_PhoneNumber_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("78314", "Ryan", "Holmes", null, "44 Worship St");
        });
    }

    @Test
    void invalid_PhoneNumber_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("78314", "Ryan", "Holmes", "7149E84566", "44 Worship St");
        });
    }

    // Address
    @Test
    void long_Address_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("EA-94122", "Chloe", "Faye", "1234567890", "10 Warwick Square Mews, Pimlico, London SW1V 2EL, UK");
        });
    }

    @Test
    void empty_Address_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("EA-94122", "Chloe", "Faye", "1234567890", "");
        });
    }

    @Test
    void null_Address_ShouldThrowIAE(){
        assertThrows(IllegalArgumentException.class, () ->{
            var testContact = new Contact("EA-94122", "Chloe", "Faye", "1234567890", null);
        });
    }


// ---------- Method Testing ----------

    // getID
    @Test
    void getID_ReturnsContactID(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertEquals("78314", testContact.getID());
    }

    // getFirstName
    @Test
    void getFirstName_ReturnsContactFirstName(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertEquals("John", testContact.getFirstName());
    }

    // setFirstName
    @Test
    void valid_SetFirstName_UpdatesContact(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        testContact.setFirstName("Jane");
        assertEquals("Jane", testContact.getFirstName());
    }

    @Test
    void invalid_SetFirstName_ShouldThrowIAE(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setFirstName("J0hnathan");
        });

        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setFirstName(null);
        });
    }

    // getLastName
    @Test
    void getLastName_ReturnsContactLastName(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertEquals("Bloom", testContact.getLastName());
    }

    // setLastName
    @Test
    void valid_SetLastName_UpdatesContact(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        testContact.setLastName("Warwick");
        assertEquals("Warwick", testContact.getLastName());
    }

    @Test
    void invalid_SetLastName_ShouldThrowIAE(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setLastName(null);
        });

        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setLastName("5mith");
        });
    }

    // getPhone
    @Test
    void getPhone_ReturnsContactPhone(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertEquals("5553331919", testContact.getPhone());
    }

    // setPhone
    @Test
    void valid_SetPhone_UpdatesContact(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        testContact.setPhone("2623518841");
        assertEquals("2623518841", testContact.getPhone());
    }

    @Test
    void invalid_SetPhone_ShouldThrowIAE(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setPhone("123-9010-1112");
        });

        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setPhone(null);
        });
    }


    // getAddress
    @Test
    void getAddress_ReturnsContactAddress(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertEquals("157 Battersea Park Rd", testContact.getAddress());
    }

    // setAddress
    @Test
    void valid_SetAddress_UpdatesContact(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        testContact.setAddress("20 Settles St");
        assertEquals("20 Settles St", testContact.getAddress());
    }

    @Test
    void invalid_SetAddress_UpdatesContact(){
        var testContact = new Contact("78314", "John", "Bloom", "5553331919", "157 Battersea Park Rd");
        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setAddress(null);
        });

        assertThrows(IllegalArgumentException.class, () ->{
            testContact.setAddress("");
        });
    }
}