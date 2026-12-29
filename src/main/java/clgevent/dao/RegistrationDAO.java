
package clgevent.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistrationDAO {

    // Create Registration Table
    public void createTable() throws SQLException {

        String sql = "CREATE TABLE REGISTRATION (" +
                     "REG_NO NUMBER, " +
                     "NAME VARCHAR2(50), " +
                     "EVENT_ID NUMBER, " +
                     "REG_DATE DATE, " +
                     "PRIMARY KEY (REG_NO, EVENT_ID))";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();
            System.out.println("Registration table created successfully.");
        }
    }

    // Create Events Table
    public void createEventsTable() throws SQLException {

        String sql = "CREATE TABLE EVENTS (" +
                     "EVENT_ID NUMBER PRIMARY KEY, " +
                     "EVENT_NAME VARCHAR2(100), " +
                     "CAPACITY NUMBER, " +
                     "ACTIVE NUMBER(1) DEFAULT 1)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();
            System.out.println("Events table created successfully.");
        }
    }

    // Register Student for an Event
    public String registerStudent(int regNo, String name,
                                  int eventId, Date regDate)
                                  throws SQLException {

        if (regNo <= 0 || eventId <= 0 ||
            name == null || name.trim().isEmpty() ||
            regDate == null) {

            return "Please enter valid registration details.";
        }

        try (Connection con = DBconnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int capacity;

                // Lock the event while checking registrations.
                String eventSql =
                    "SELECT CAPACITY FROM EVENTS " +
                    "WHERE EVENT_ID = ? AND ACTIVE = 1 FOR UPDATE";

                try (PreparedStatement ps = con.prepareStatement(eventSql)) {

                    ps.setInt(1, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return "Event not found or inactive.";
                        }

                        capacity = rs.getInt("CAPACITY");
                    }
                }

                // Check duplicate registration.
                String duplicateSql =
                    "SELECT COUNT(*) FROM REGISTRATION " +
                    "WHERE REG_NO = ? AND EVENT_ID = ?";

                try (PreparedStatement ps = con.prepareStatement(duplicateSql)) {

                    ps.setInt(1, regNo);
                    ps.setInt(2, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        rs.next();

                        if (rs.getInt(1) > 0) {
                            con.rollback();
                            return "You have already registered for this event.";
                        }
                    }
                }

                // Check event capacity.
                String countSql =
                    "SELECT COUNT(*) FROM REGISTRATION WHERE EVENT_ID = ?";

                try (PreparedStatement ps = con.prepareStatement(countSql)) {

                    ps.setInt(1, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        rs.next();

                        int registeredCount = rs.getInt(1);

                        if (registeredCount >= capacity) {
                            con.rollback();
                            return "Event full.";
                        }
                    }
                }

                // Insert registration.
                String insertSql =
                    "INSERT INTO REGISTRATION " +
                    "(REG_NO, NAME, EVENT_ID, REG_DATE) " +
                    "VALUES (?, ?, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                    ps.setInt(1, regNo);
                    ps.setString(2, name);
                    ps.setInt(3, eventId);
                    ps.setDate(4, regDate);

                    ps.executeUpdate();
                }

                con.commit();

                return "Registration successful.";

            } catch (SQLException e) {

                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }

                throw e;
            }
        }
    }

    // Cancel Student Registration
    public String cancelRegistration(int regNo, int eventId)
            throws SQLException {

        String sql =
            "DELETE FROM REGISTRATION " +
            "WHERE REG_NO = ? AND EVENT_ID = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, regNo);
            ps.setInt(2, eventId);

            int result = ps.executeUpdate();

            if (result > 0) {
                return "Registration cancelled successfully.";
            } else {
                return "Registration not found.";
            }
        }
    }

    // Update Registration Primary Key
    // Do not execute until the existing Oracle table is inspected.
    public void updateRegistrationPrimaryKey() throws SQLException {

        String constraintName;

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT CONSTRAINT_NAME FROM USER_CONSTRAINTS " +
                 "WHERE TABLE_NAME = 'REGISTRATION' " +
                 "AND CONSTRAINT_TYPE = 'P'");
             ResultSet rs = ps.executeQuery()) {

            if (!rs.next()) {
                throw new SQLException("Primary key not found.");
            }

            constraintName = rs.getString("CONSTRAINT_NAME");
        }

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "ALTER TABLE REGISTRATION DROP CONSTRAINT " +
                 constraintName)) {

            ps.executeUpdate();
        }

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "ALTER TABLE REGISTRATION ADD CONSTRAINT " +
                 "PK_REG_EVENT PRIMARY KEY (REG_NO, EVENT_ID)")) {

            ps.executeUpdate();
        }

        System.out.println("Registration primary key updated successfully.");
    }

    // Add New Event
    public String addEvent(int eventId, String eventName,
                           int capacity) throws SQLException {

        if (eventId <= 0 || capacity <= 0 ||
            eventName == null || eventName.trim().isEmpty()) {

            return "Please enter valid event details.";
        }

        String sql =
            "INSERT INTO EVENTS " +
            "(EVENT_ID, EVENT_NAME, CAPACITY, ACTIVE) " +
            "VALUES (?, ?, ?, 1)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, eventId);
            ps.setString(2, eventName.trim());
            ps.setInt(3, capacity);

            ps.executeUpdate();

            return "Event added successfully.";
        }
    }

    // Update Existing Event
    public String updateEvent(int eventId, String eventName,
                              int capacity) throws SQLException {

        if (eventId <= 0 || capacity <= 0 ||
            eventName == null || eventName.trim().isEmpty()) {

            return "Please enter valid event details.";
        }

        try (Connection con = DBconnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                // Lock the event while checking its current registrations.
                String eventSql =
                    "SELECT EVENT_ID FROM EVENTS " +
                    "WHERE EVENT_ID = ? FOR UPDATE";

                try (PreparedStatement ps = con.prepareStatement(eventSql)) {

                    ps.setInt(1, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return "Event ID not found.";
                        }
                    }
                }

                // Count existing registrations.
                String countSql =
                    "SELECT COUNT(*) FROM REGISTRATION WHERE EVENT_ID = ?";

                try (PreparedStatement ps = con.prepareStatement(countSql)) {

                    ps.setInt(1, eventId);

                    try (ResultSet rs = ps.executeQuery()) {

                        rs.next();

                        int registeredCount = rs.getInt(1);

                        if (capacity < registeredCount) {
                            con.rollback();

                            return "Capacity cannot be less than the " +
                                   "number of existing registrations.";
                        }
                    }
                }

                // Update event details.
                String updateSql =
                    "UPDATE EVENTS SET EVENT_NAME = ?, CAPACITY = ? " +
                    "WHERE EVENT_ID = ?";

                try (PreparedStatement ps = con.prepareStatement(updateSql)) {

                    ps.setString(1, eventName.trim());
                    ps.setInt(2, capacity);
                    ps.setInt(3, eventId);

                    ps.executeUpdate();
                }

                con.commit();

                return "Event updated successfully.";

            } catch (SQLException e) {

                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }

                throw e;
            }
        }
    }

    // Create Users Table
    public void createUsersTable() throws SQLException {

        String sql = "CREATE TABLE USERS (" +
                     "REG_NO NUMBER PRIMARY KEY, " +
                     "NAME VARCHAR2(50) NOT NULL, " +
                     "EMAIL VARCHAR2(100) UNIQUE NOT NULL, " +
                     "PASSWORD VARCHAR2(100) NOT NULL)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.executeUpdate();

            System.out.println("Users table created successfully.");
        }
    }
}
