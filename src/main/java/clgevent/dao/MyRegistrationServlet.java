
package clgevent.dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/MyRegistrationsServlet")
public class MyRegistrationServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("regNo") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        int regNo = (Integer) session.getAttribute("regNo");

        List<String[]> registrations = new ArrayList<>();

        String sql =
            "SELECT r.REG_NO, r.NAME, r.EVENT_ID, " +
            "e.EVENT_NAME, r.REG_DATE " +
            "FROM REGISTRATION r " +
            "JOIN EVENTS e ON r.EVENT_ID = e.EVENT_ID " +
            "WHERE r.REG_NO = ? " +
            "ORDER BY r.EVENT_ID";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, regNo);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    java.sql.Date date = rs.getDate("REG_DATE");

                    String[] row = {
                        String.valueOf(rs.getInt("REG_NO")),
                        escapeHtml(rs.getString("NAME")),
                        String.valueOf(rs.getInt("EVENT_ID")),
                        escapeHtml(rs.getString("EVENT_NAME")),
                        date == null ? "" : date.toString()
                    };

                    registrations.add(row);
                }
            }

            request.setAttribute("registrations", registrations);

        } catch (SQLException e) {

            e.printStackTrace();

            request.setAttribute(
                "errorMessage",
                "Unable to load your registrations. Please try again."
            );
        }

        request.getRequestDispatcher("/MyRegistration.jsp")
               .forward(request, response);
    }

    private String escapeHtml(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
