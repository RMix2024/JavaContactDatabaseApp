package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class ContactDAO {

    public void insertContact(String first, String last, String phone, String email) throws SQLException {
        String sql = "INSERT INTO contacts (first_name, last_name, phone, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, first);
            ps.setString(2, last);
            ps.setString(3, phone);
            ps.setString(4, email);

            ps.executeUpdate();
        }
    }

    public void printAllContacts() throws SQLException {
        String sql = "SELECT id, first_name, last_name, phone, email FROM contacts ORDER BY id";

        try (Connection conn = DB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println();
            System.out.println("Contacts");
            System.out.println("========");

            boolean any = false;
            while (rs.next()) {
                any = true;
                int id = rs.getInt("id");
                String first = rs.getString("first_name");
                String last = rs.getString("last_name");
                String phone = rs.getString("phone");
                String email = rs.getString("email");

                System.out.printf("%d) %s %s | %s | %s%n", id, first, last, phone, email);
            }

            if (!any) {
                System.out.println("No contacts found.");
            }
            System.out.println();
        }
    }
}
