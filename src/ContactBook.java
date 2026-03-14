import java.util.ArrayList;

public class ContactBook {
    private ArrayList<Contact> contacts;

    //  Contact book constructor.
    public ContactBook() {
        this.contacts = new ArrayList<>();
    }

    //  Addition method
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    //   View all contacts method
    public void viewContacts() {
        if (contacts.size() == 0) {
            System.out.println("No contacts found");
        } else {
            for (Contact contact : contacts) {
                System.out.println(contact.getFirstName() + " " + contact.getLastName());
                System.out.println(contact.getEmail());
                System.out.println(contact.getPhone());
                System.out.println(contact.getTag());
                System.out.println();
            }
        }
    }

    public void searchContact(String name) {
        boolean foundAMatch = false;
        for (Contact contact : contacts) {
            if (name.equalsIgnoreCase(contact.getFirstName()) || name.equalsIgnoreCase(contact.getLastName())) {
                foundAMatch = true;
                System.out.println("Found A match");
                System.out.println(contact.getFirstName() + " " + contact.getLastName());
                System.out.println(contact.getEmail());
                System.out.println(contact.getPhone());
                System.out.println(contact.getTag());
                System.out.println();
            }
        }
        if (!foundAMatch) {
            System.out.println("No contact with that name was found.");
        }
    }

    public void removeContact(String firstName) {
        boolean contactToBeRemoved = false;
        for (Contact contact : contacts) {
            if (firstName.equals(contact.getFirstName())) {
                contactToBeRemoved = true;
                contacts.remove(contact);
                System.out.println("Removed " + contact.getFirstName());
                break;
            }
        }
        if (!contactToBeRemoved) {
            System.out.println("No contact with that name was found.");
        }
    }

    public Contact findContact(String firstName) {
        for (Contact contact : contacts) {
            if (firstName.equals(contact.getFirstName())) {
                return contact;
            }
        }
        return null;
    }
}


