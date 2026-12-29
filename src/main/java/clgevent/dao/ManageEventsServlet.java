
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

@WebServlet("/ManageEventsServlet")
public class ManageEventsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check Admin Authorization
        if (session == null ||
            !"ADMIN".equals(session.getAttribute("adminRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Admin access required."
            );
            return;
        }

        List<String[]> events = new ArrayList<>();

        String sql =
            "SELECT EVENT_ID, EVENT_NAME, CAPACITY, ACTIVE " +
            "FROM EVENTS ORDER BY EVENT_ID";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String[] event = {
                    String.valueOf(rs.getInt("EVENT_ID")),
                    escapeHtml(rs.getString("EVENT_NAME")),
                    String.valueOf(rs.getInt("CAPACITY")),
                    rs.getInt("ACTIVE") == 1 ? "Active" : "Inactive"
                };

                events.add(event);
            }

            request.setAttribute("events", events);

        } catch (SQLException e) {

            log("Unable to load events.", e);

            request.setAttribute(
                "errorMessage",
                "Unable to load events. Please try again."
            );
        }

        request.getRequestDispatcher("/ManageEvents.jsp")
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
