import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "CJ", "GOAT", "1234567890", "123 Main St");

        service.addContact(contact);
        assertEquals(1, service.getContacts().size());
    }

    @Test
    public void testAddDuplicateContactId() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("1", "Tristian", "Ahmeer", "1234567890", "123 Main St");
        Contact contact2 = new Contact("1", "Dorothy"
        		+ "", "Smith", "0987654321", "3D2y Luffy St");

        service.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Aaliyah", "Drakeford", "1234567890", "123 bark St");

        service.addContact(contact);
        service.deleteContact("1");

        assertEquals(0, service.getContacts().size());
    }

    @Test
    public void testUpdateFields() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Cornell", "Drakeford", "1234567890", "123 JOY St");

        service.addContact(contact);

        service.updateFirstName("1", "Jane");
        assertEquals("Jane", contact.getFirstName());

        service.updateLastName("1", "Smith");
        assertEquals("Smith", contact.getLastName());

        service.updatePhone("1", "0987654321");
        assertEquals("0987654321", contact.getPhone());

        service.updateAddress("1", "456 Oak St");
        assertEquals("456 Oak St", contact.getAddress());
    }
}