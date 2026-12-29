
package clgevent.dao;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Check Admin Session
        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("adminRole"))) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Admin access required."
            );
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

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "Invalid security token."
            );
            return;
        }

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        try {

            String eventIdText = request.getParameter("eventId");
            String eventName = request.getParameter("eventName");
            String capacityText = request.getParameter("capacity");

            if (eventIdText == null || eventName == null ||
                capacityText == null ||
                eventName.trim().isEmpty() ||
                capacityText.trim().isEmpty()) {

                out.println("<h3>Please fill all the fields.</h3>");
                return;
            }

            if (eventName.trim().length() > 100) {
                out.println("<h3>Event name is too long.</h3>");
                return;
            }

            int eventId = Integer.parseInt(eventIdText.trim());
            int capacity = Integer.parseInt(capacityText.trim());

            if (eventId <= 0 || capacity <= 0) {

                out.println(
                    "<h3>Event ID and capacity must be greater than zero.</h3>"
                );
                return;
            }

            RegistrationDAO dao = new RegistrationDAO();

            String result = dao.addEvent(
                eventId, eventName.trim(), capacity
            );

            if ("Event added successfully.".equals(result)) {

                response.sendRedirect(
                    request.getContextPath() + "/ManageEventsServlet"
                );
                return;
            }

            out.println("<html><body>");
            out.println("<h2>" + escapeHtml(result) + "</h2>");
            out.println("<a href='" + request.getContextPath()
                    + "/AddEvent.jsp'>Add Another Event</a>");
            out.println("<br><br>");
            out.println("<a href='" + request.getContextPath()
                    + "/AdminDashboard.jsp'>Dashboard</a>");
            out.println("</body></html>");

        } catch (NumberFormatException e) {

            out.println("<h3>Enter valid numeric values.</h3>");

        } catch (SQLException e) {

            log("Error adding event.", e);

            out.println(
                "<h3>Unable to add event. Please try again.</h3>"
            );
        }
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
