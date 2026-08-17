import java.util.ArrayList;
import java.util.List;

public class ContactService {

    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        for (Contact c : contacts) {
            if (c.getContactId().equals(contact.getContactId())) {
                throw new IllegalArgumentException("Duplicate contact ID");
            }
        }
        contacts.add(contact);
    }

    public void deleteContact(String contactId) {
        contacts.removeIf(contact -> contact.getContactId().equals(contactId));
    }

    private Contact getContactById(String contactId) {
        for (Contact c : contacts) {
            if (c.getContactId().equals(contactId)) {
                return c;
            }
        }
        throw new IllegalArgumentException("Contact not found");
    }

    public void updateFirstName(String contactId, String firstName) {
        getContactById(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        getContactById(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        getContactById(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        getContactById(contactId).setAddress(address);
    }

    public List<Contact> getContacts() {
        return contacts;
    }
}
