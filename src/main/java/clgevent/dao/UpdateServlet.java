
package clgevent.dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/UpdateEventServlet")
public class UpdateServlet extends HttpServlet {

    // Load Existing Event
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("adminRole"))) {

            response.sendError(403, "Admin access required.");
            return;
        }

        try {

            int eventId = Integer.parseInt(
                request.getParameter("eventId")
            );

            if (eventId <= 0) {
                response.sendError(400, "Invalid event ID.");
                return;
            }

            String sql =
                "SELECT EVENT_ID, EVENT_NAME, CAPACITY " +
                "FROM EVENTS WHERE EVENT_ID = ?";

            try (Connection con = DBconnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, eventId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        response.sendError(404, "Event not found.");
                        return;
                    }

                    request.setAttribute(
                        "eventId", rs.getInt("EVENT_ID")
                    );

                    request.setAttribute(
                        "eventName",
                        escapeHtml(rs.getString("EVENT_NAME"))
                    );

                    request.setAttribute(
                        "capacity", rs.getInt("CAPACITY")
                    );
                }
            }

            request.getRequestDispatcher("/UpdateEvent.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(400, "Invalid event ID.");

        } catch (SQLException e) {

            log("Error loading event.", e);
            response.sendError(500, "Unable to load event.");
        }
    }

    // Update Existing Event
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check Admin Authorization
        if (session == null ||
            !"ADMIN".equals(session.getAttribute("adminRole"))) {

            response.sendError(403, "Admin access required.");
            return;
        }

        // Verify CSRF Token
        String sessionToken =
            (String) session.getAttribute("adminCsrfToken");

        String requestToken =
            request.getParameter("csrfToken");

        if (sessionToken == null ||
            requestToken == null ||
            !sessionToken.equals(requestToken)) {

            response.sendError(403, "Invalid security token.");
            return;
        }

        try {

            String eventIdText = request.getParameter("eventId");
            String eventName = request.getParameter("eventName");
            String capacityText = request.getParameter("capacity");

            if (eventIdText == null ||
                eventName == null ||
                capacityText == null ||
                eventName.trim().isEmpty() ||
                capacityText.trim().isEmpty() ||
                eventName.trim().length() > 100) {

                response.sendError(400, "Invalid event details.");
                return;
            }

            int eventId = Integer.parseInt(eventIdText.trim());
            int capacity = Integer.parseInt(capacityText.trim());

            if (eventId <= 0 || capacity <= 0) {

                response.sendError(400, "Invalid event ID or capacity.");
                return;
            }

            RegistrationDAO dao = new RegistrationDAO();

            String result = dao.updateEvent(
                eventId, eventName.trim(), capacity
            );

            if ("Event updated successfully.".equals(result)) {

                response.sendRedirect(
                    request.getContextPath() + "/ManageEventsServlet"
                );

                return;
            }

            request.setAttribute("eventId", eventId);

            request.setAttribute(
                "eventName", escapeHtml(eventName.trim())
            );

            request.setAttribute("capacity", capacity);

            request.setAttribute("errorMessage", result);

            request.getRequestDispatcher("/UpdateEvent.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {

            response.sendError(400, "Enter valid numeric values.");

        } catch (SQLException e) {

            log("Error updating event.", e);
            response.sendError(500, "Unable to update event.");
        }
    }

    // Escape HTML Characters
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
