
package clgevent.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AdminDAO {

    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;

    // Create Admin Table
    public void createAdminsTable() throws SQLException {

        String sql = "CREATE TABLE ADMINS (" +
                     "ADMIN_ID NUMBER PRIMARY KEY, " +
                     "ADMIN_USERNAME VARCHAR2(50) UNIQUE NOT NULL, " +
                     "PASSWORD_HASH VARCHAR2(512) NOT NULL)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();
            System.out.println("Admin table created successfully.");
        }
    }

    // Create the First Admin Account
    public boolean createInitialAdmin(String username, char[] password)
            throws SQLException {

        if (username == null || username.trim().isEmpty() ||
            password == null || password.length < 8) {

            throw new IllegalArgumentException(
                "Enter a valid username and password of at least 8 characters."
            );
        }

        try (Connection con = DBconnection.getConnection()) {

            String countSql = "SELECT COUNT(*) FROM ADMINS";

            try (PreparedStatement ps = con.prepareStatement(countSql);
                 ResultSet rs = ps.executeQuery()) {

                rs.next();

                if (rs.getInt(1) > 0) {
                    return false;
                }
            }

            String hash = hashPassword(password);

            String sql =
                "INSERT INTO ADMINS " +
                "(ADMIN_ID, ADMIN_USERNAME, PASSWORD_HASH) " +
                "VALUES (1, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, username.trim());
                ps.setString(2, hash);

                ps.executeUpdate();
                return true;
            }
        }
    }

    // Verify Admin Login
    public boolean validateAdmin(String username, char[] password)
            throws SQLException {

        if (username == null || password == null) {
            return false;
        }

        String sql =
            "SELECT PASSWORD_HASH FROM ADMINS " +
            "WHERE ADMIN_USERNAME = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username.trim());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return verifyPassword(
                        password,
                        rs.getString("PASSWORD_HASH")
                    );
                }

                return false;
            }
        }
    }

    // Generate Secure Password Hash
    private String hashPassword(char[] password) {

        try {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);

            PBEKeySpec spec =
                new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH);

            byte[] hash = SecretKeyFactory
                .getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec)
                .getEncoded();

            spec.clearPassword();

            return ITERATIONS + "$" +
                   Base64.getEncoder().encodeToString(salt) + "$" +
                   Base64.getEncoder().encodeToString(hash);

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(
                "Password hashing failed.", e
            );
        }
    }

    // Compare Entered Password with Stored Hash
    private boolean verifyPassword(char[] password, String storedHash) {

        try {
            String[] parts = storedHash.split("\\$");

            if (parts.length != 3) {
                return false;
            }

            int iterations = Integer.parseInt(parts[0]);

            if (iterations < 100000 || iterations > 1000000) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] originalHash = Base64.getDecoder().decode(parts[2]);

            PBEKeySpec spec = new PBEKeySpec(
                password, salt, iterations, originalHash.length * 8
            );

            byte[] enteredHash = SecretKeyFactory
                .getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec)
                .getEncoded();

            spec.clearPassword();

            return MessageDigest.isEqual(
                originalHash, enteredHash
            );

        } catch (Exception e) {
            return false;
        }
    }
}
