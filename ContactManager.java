import java.io.*;
import java.util.ArrayList;

public class ContactManager {
    private ArrayList<Contact> contacts;
    private final String FILE_NAME = "contacts.txt";

    public ContactManager() {
        contacts = new ArrayList<>();
        loadContacts();
    }


    public void addContact(Contact c) {
        contacts.add(c);
        saveContacts();
        System.out.println("Contact added!");
    }


    public void showContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        for (Contact c : contacts) {
            System.out.println("Name: " + c.getName() +
                    ", Phone: " + c.getPhone() +
                    ", Email: " + c.getEmail());
        }
    }


    public Contact searchContact(String name) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }


    public void deleteContact(String name) {
        Contact c = searchContact(name);
        if (c != null) {
            contacts.remove(c);
            saveContacts();
            System.out.println("Contact deleted!");
        } else {
            System.out.println("Contact not found.");
        }
    }


    private void saveContacts() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Contact c : contacts) {
                bw.write(c.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving contacts.");
        }
    }


    private void loadContacts() {
        File file = new File(FILE_NAME);

        if (!file.exists()) return;  // file will be created when saving

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                contacts.add(Contact.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Error loading contacts.");
        }
    }
}
