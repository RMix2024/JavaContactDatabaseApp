package app;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ContactDAO dao = new ContactDAO();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("Menu");
                System.out.println("1) Add contact");
                System.out.println("2) Display contacts");
                System.out.println("3) Exit");
                System.out.print("Choose an option: ");

                String choice = sc.nextLine().trim();

                if (choice.equals("1")) {
                    String first = promptRequired(sc, "First name");
                    String last  = promptRequired(sc, "Last name");
                    String phone = promptRequired(sc, "Phone number");
                    String email = promptRequired(sc, "E mail address");

                    try {
                        dao.insertContact(first, last, phone, email);
                        System.out.println("Saved.");
                        System.out.println();
                    } catch (SQLException ex) {
                        System.out.println("Database error while saving.");
                        System.out.println(ex.getMessage());
                        System.out.println();
                    }

                } else if (choice.equals("2")) {
                    try {
                        dao.printAllContacts();
                    } catch (SQLException ex) {
                        System.out.println("Database error while reading.");
                        System.out.println(ex.getMessage());
                        System.out.println();
                    }

                } else if (choice.equals("3")) {
                    System.out.println("Goodbye.");
                    break;

                } else {
                    System.out.println("Invalid choice. Try 1, 2, or 3.");
                    System.out.println();
                }
            }
        }
    }

    private static String promptRequired(Scanner sc, String label) {
        while (true) {
            System.out.print(label + ": ");
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Required field. Please enter a value.");
        }
    }
}
