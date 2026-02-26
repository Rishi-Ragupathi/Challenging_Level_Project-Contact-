package Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static PhoneBook phoneBook;

    public static void main(String[] args) {

        if (args.length > 0) {
            phoneBook = new PhoneBook(args[0]);
        } else {
            phoneBook = new PhoneBook(null);
        }

        menu();
    }

    public static void menu() {
        while (true) {
            System.out.print("[menu] Enter action (add, list, search, count, exit): ");
            String option = sc.nextLine();

            switch (option) {
                case "add":
                    add();
                    System.out.println();
                    break;

                case "list":
                    list();
                    break;

                case "search":
                    search();
                    System.out.println();
                    break;

                case "count":
                    count();
                    System.out.println();
                    break;

                case "exit":
                    return;
            }
        }
    }

    private static void add() {
        System.out.print("Enter the type (person, organization): ");
        String type = sc.nextLine();

        if (type.equals("person")) {
            addPerson();
        } else if (type.equals("organization")) {
            addOrganization();
        }

        System.out.println("The record added.");
    }

    private static void addPerson() {
        System.out.print("Enter the name: ");
        String name = sc.nextLine();

        System.out.print("Enter the surname: ");
        String surname = sc.nextLine();

        System.out.print("Enter the birth date: ");
        String birth = sc.nextLine();
        if (birth.isBlank()) {
            System.out.println("Bad birth date!");
            birth = "[no data]";
        }

        System.out.print("Enter the gender (M, F): ");
        String gender = sc.nextLine();
        if (!gender.equals("M") && !gender.equals("F")) {
            System.out.println("Bad gender!");
            gender = "[no data]";
        }

        System.out.print("Enter the number: ");
        String number = sc.nextLine();

        phoneBook.add(new Person(name, surname, birth, gender, number));
    }

    private static void addOrganization() {
        System.out.print("Enter the organization name: ");
        String name = sc.nextLine();

        System.out.print("Enter the address: ");
        String address = sc.nextLine();

        System.out.print("Enter the number: ");
        String number = sc.nextLine();

        phoneBook.add(new Organization(name, address, number));
    }

    private static void list() {
        if (phoneBook == null) {
            System.out.println("Phone Book is Empty!");
        } else {
            show();
        }

        System.out.print("[list] Enter action ([number], back): ");
        String option = sc.nextLine();

        if (option.equals("back")) {
            System.out.println();
            return;
        }

        try {
            int index = Integer.parseInt(option) - 1;
            if (index >= 0 && index < phoneBook.count()) {
                System.out.println();
                System.out.println(phoneBook.get(index));
                System.out.println();
                record(index);
            }
        } catch (Exception ignore) {
        }
    }

    private static void record(int index) {
        while (true) {
            System.out.print("[record] Enter action (edit, delete, menu): ");
            String option = sc.nextLine();

            switch (option) {
                case "edit":
                    edit(index);
                    System.out.println();
                    break;

                case "delete":
                    phoneBook.remove(index);
                    System.out.println("The record removed!");
                    System.out.println();
                    return;

                case "menu":
                    System.out.println();
                    return;
            }
        }
    }

    private static void edit(int index) {
        Contact contact = phoneBook.get(index);

        List<String> fields = contact.getEditableFields();

        System.out.print("Select a field (");
        for (int i = 0; i < fields.size(); i++) {
            System.out.print(fields.get(i));
            if (i < fields.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("):");

        String field = sc.nextLine();

        System.out.print("Enter " + field + ": ");
        String value = sc.nextLine();

        contact.setField(field, value);

        System.out.println("Saved");
        System.out.println(contact);
    }

    private static void show() {
        for (int i = 0; i < phoneBook.count(); i++) {
            System.out.println((i + 1) + ". " + phoneBook.get(i).getName());
        }
    }

    private static void search() {
        System.out.print("Enter search query: ");
        String query = sc.nextLine();

        List<Integer> found = new ArrayList<>();

        for (int i = 0; i < phoneBook.count(); i++) {
            Contact contact = phoneBook.get(i);

            for (String field : contact.getEditableFields()) {
                String value = contact.getFieldValue(field);
                if (value != null && value.matches("(?i).*" + query + ".*")) {
                    found.add(i);
                    break;
                }
            }
        }

        System.out.println("Found " + found.size() + " result" + (found.size() == 1 ? ":" : "s:"));

        for (int i = 0; i < found.size(); i++) {
            System.out.println((i + 1) + ". " + phoneBook.get(found.get(i)).getName());
        }

        while (true) {
            System.out.print("[search] Enter action ([number], back, again): ");
            String option = sc.nextLine();

            if (option.equals("back")) {
                return;
            }

            if (option.equals("again")) {
                search();
                return;
            }

            try {
                int index = Integer.parseInt(option) - 1;

                if (index >= 0 && index < found.size()) {
                    int realIndex = found.get(index);
                    System.out.println();
                    System.out.println(phoneBook.get(realIndex));
                    System.out.println();
                    record(realIndex);
                    return;
                }
            } catch (Exception ignored) {
            }
        }
    }

    private static void count() {
        System.out.println("The Phone Book has " + phoneBook.count() + " records.");
    }
}
