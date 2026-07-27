import java.util.ArrayList;

public class ContactManager {
    private ArrayList<Contact> contacts = new ArrayList<>();

    // Add contact with duplicate check
    public void addContact(Contact contact) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(contact.getName()) ||
                c.getPhone().equals(contact.getPhone())) {
                System.out.println("Duplicate contact! Name or phone already exists.");
                return;
            }
        }
        contacts.add(contact);
        System.out.println("Contact added successfully!");
    }

    // Search by name
    public void searchByName(String name) {
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                c.displayContact();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Contact not found!");
        }
    }

    // Search by phone number
    public void searchByPhone(String phone) {
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                c.displayContact();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Contact not found!");
        }
    }

    // Delete contact
    public void deleteContact(String name) {
        boolean removed = contacts.removeIf(
            c -> c.getName().equalsIgnoreCase(name)
        );

        if (removed) {
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }

    // View all contacts
    public void viewContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }
        for (Contact c : contacts) {
            c.displayContact();
        }
    }
}
