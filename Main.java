import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactManager manager = new ContactManager();

        while (true) {
            System.out.println("\n--- Contact App ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    manager.addContact(new Contact(name, phone, email));
                    break;

                case 2:
                    manager.showContacts();
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String sName = sc.nextLine();
                    Contact result = manager.searchContact(sName);
                    if (result != null) {
                        System.out.println("Found: Name: " + result.getName() +
                                ", Phone: " + result.getPhone() +
                                ", Email: " + result.getEmail());
                    } else {
                        System.out.println("Not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter name to delete: ");
                    String dName = sc.nextLine();
                    manager.deleteContact(dName);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
