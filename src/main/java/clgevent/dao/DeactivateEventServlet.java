
package clgevent.dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/DeactivateEventServlet")
public class DeactivateEventServlet extends HttpServlet {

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

            int eventId = Integer.parseInt(
                request.getParameter("eventId")
            );

            if (eventId <= 0) {
                response.sendError(400, "Invalid event ID.");
                return;
            }

            String sql =
                "UPDATE EVENTS SET ACTIVE = 0 " +
                "WHERE EVENT_ID = ? AND ACTIVE = 1";

            try (Connection con = DBconnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, eventId);

                int result = ps.executeUpdate();

                if (result == 0) {
                    response.sendError(
                        404, "Active event not found."
                    );
                    return;
                }
            }

            response.sendRedirect(
                request.getContextPath() + "/ManageEventsServlet"
            );

        } catch (NumberFormatException e) {

            response.sendError(400, "Invalid event ID.");

        } catch (SQLException e) {

            log("Error deactivating event.", e);
            response.sendError(500, "Unable to deactivate event.");
        }
    }
}
