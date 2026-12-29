
package clgevent.dao;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;
import java.io.Console;

public class AdminSetup {

    public static void main(String[] args) {

        AdminDAO dao = new AdminDAO();
        Scanner sc = new Scanner(System.in);

        char[] password = null;
        char[] confirmPassword = null;

        try {
            System.out.print("Enter Admin Username: ");
            String username = sc.nextLine().trim();

            Console console = System.console();

            if (console != null) {

                password = console.readPassword(
                    "Enter Admin Password: "
                );

                confirmPassword = console.readPassword(
                    "Confirm Admin Password: "
                );

            } else {

                System.out.println(
                    "Password will be visible while typing in Eclipse."
                );

                System.out.print("Enter Admin Password: ");
                password = sc.nextLine().toCharArray();

                System.out.print("Confirm Admin Password: ");
                confirmPassword = sc.nextLine().toCharArray();
            }

            if (!Arrays.equals(password, confirmPassword)) {
                System.out.println("Passwords do not match.");
                return;
            }

            try {
                dao.createAdminsTable();
            } catch (SQLException e) {
                // Oracle error 955 means the table already exists.
                if (e.getErrorCode() != 955) {
                    throw e;
                }
            }

            boolean created =
                dao.createInitialAdmin(username, password);

            if (created) {
                System.out.println(
                    "Admin account created successfully!"
                );
            } else {
                System.out.println(
                    "An admin account already exists."
                );
            }

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } catch (SQLException e) {

            System.out.println(
                "Database error: " + e.getMessage()
            );

        } finally {

            if (password != null) {
                Arrays.fill(password, '\0');
            }

            if (confirmPassword != null) {
                Arrays.fill(confirmPassword, '\0');
            }
        }
    }
}
