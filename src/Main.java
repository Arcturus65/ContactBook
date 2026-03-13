// Importing Array List package
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ContactBook contactBook = new ContactBook();
        viewMenu(contactBook);

    }

    public static void viewMenu(ContactBook contactBook) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("Contact Book Menu");
            System.out.println("1. View Contacts");
            System.out.println("2. Add Contact");
            System.out.println("3. Contact search");
            System.out.println("4. Delete Contact");
            System.out.println("5. Update Contact");
            System.out.println("6. Exit");
            int userInput = input.nextInt(); input.nextLine();
            if (userInput == 1) {
                contactBook.viewContacts();
            } else if (userInput == 2) {
                addContact(contactBook);
            } else if (userInput == 3) {
                System.out.println("Enter the name you wish to search for");
                String searchName = input.nextLine();
                contactBook.searchContact(searchName);
            } else if  (userInput == 4) {
                System.out.println("Enter the name you wish to remove.");
                String removeName = input.nextLine();
                contactBook.removeContact(removeName);
            } else if (userInput == 5) {
                System.out.println("Enter the name you wish to update.");
                String updateName = input.nextLine();
                Contact contactToBeUpdated = contactBook.findContact(updateName);
                if (contactToBeUpdated != null) {
                    System.out.println("What would you like to update?");
                    System.out.println("1. First name.");
                    System.out.println("2. Last name.");
                    System.out.println("3. Email.");
                    System.out.println("4. Phone number.");
                    System.out.println("5. Tag.");
                    int userChoice = input.nextInt(); input.nextLine();
                    if (userChoice == 1) {
                        System.out.println("Enter new first name");
                        contactToBeUpdated.setFirstName(input.nextLine());
                        System.out.println("First name updated successfully.");
                    } else if (userChoice == 2) {
                        System.out.println("Enter new last name");
                        contactToBeUpdated.setLastName(input.nextLine());
                        System.out.println("Last name updated successfully.");
                    } else if (userChoice == 3) {
                        System.out.println("Enter new email");
                        contactToBeUpdated.setEmail(input.nextLine());
                        System.out.println("Email updated successfully.");
                    } else  if (userChoice == 4) {
                        System.out.println("Enter phone number");
                        contactToBeUpdated.setPhone(input.nextLine());
                        System.out.println("Phone number updated successfully.");
                    }  else if (userChoice == 5) {
                        System.out.println("Enter new tag");
                        contactToBeUpdated.setTag(input.nextLine());
                        System.out.println("Tag updated successfully.");
                    } else {
                        System.out.println("Invalid choice.");
                    }
                } else {
                    System.out.println("Contact not found");
                }

            } else {
                break;
            }
        }
    }

    public static void addContact(ContactBook contactBook) {
        Scanner input = new Scanner(System.in);
        do {
            System.out.println("Please Provide Contact Info");
            System.out.println("Enter First Name:");
            String firstName = input.nextLine();
            System.out.println("Enter Last Name:");
            String lastName = input.nextLine();
            System.out.println("Enter Email:");
            String email = input.nextLine();
            System.out.println("Enter Phone Number:");
            String phone = input.nextLine();
            System.out.println("Enter Tag:");
            String tag = input.nextLine();
            contactBook.addContact(new Contact(firstName, lastName, email, phone, tag));
            System.out.println("Do you want to add more contacts?");
            String addMore = input.nextLine();
            if (addMore.equalsIgnoreCase("yes")) {
                continue;
            } else  {
                break;
            }

        } while (true);
    }
}

