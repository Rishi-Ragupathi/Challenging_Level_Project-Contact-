package Contact;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PhoneBook {

    private List<Contact> contacts;
    private final String fileName;

    public PhoneBook(String fileName) {
        this.fileName = fileName;
        this.contacts = new ArrayList<>();

        if (fileName != null) {
            File file = new File(fileName);
            if (file.exists()) {
                load();
            }
        }
    }

    public void add(Contact contact) {
        contacts.add(contact);
        save();
    }

    public void remove(int index) {
        contacts.remove(index);
        save();
    }

    public Contact get(int index) {
        return contacts.get(index);
    }

    public int count() {
        return contacts.size();
    }

    public List<Contact> getAll() {
        return contacts;
    }

    private void save() {
        if (fileName == null) return;

        try (FileOutputStream fos = new FileOutputStream(fileName);
             BufferedOutputStream bos = new BufferedOutputStream(fos);
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(contacts);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void load() {
        try (FileInputStream fis = new FileInputStream(fileName);
             BufferedInputStream bis = new BufferedInputStream(fis);
             ObjectInputStream ois = new ObjectInputStream(bis);) {

            contacts = (List<Contact>) ois.readObject();

        } catch (IOException | ClassNotFoundException e) {
            contacts = new ArrayList<>();
        }
    }
}
