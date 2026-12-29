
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

@WebServlet("/CancelRegistrationServlet")
public class CancelRegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("regNo") == null) {
            response.sendRedirect("Login.jsp");
            return;
        }

        try {
            String eventIdText = request.getParameter("eventId");

            if (eventIdText == null || eventIdText.trim().isEmpty()) {
                out.println("<h3>Please enter an Event ID.</h3>");
                return;
            }

            int regNo = (Integer) session.getAttribute("regNo");
            int eventId = Integer.parseInt(eventIdText);

            if (eventId <= 0) {
                out.println("<h3>Enter a valid Event ID.</h3>");
                return;
            }

            RegistrationDAO dao = new RegistrationDAO();

            String result = dao.cancelRegistration(regNo, eventId);

            out.println("<html><body style='font-family:Arial;text-align:center;padding:40px;'>");
            out.println("<h2>" + escapeHtml(result) + "</h2>");
            out.println("<a href='MyRegistrationsServlet'>My Registrations</a>");
            out.println("<br><br><a href='index.jsp'>Home</a>");
            out.println("</body></html>");

        } catch (NumberFormatException e) {

            out.println("<h3>Please enter a valid Event ID.</h3>");

        } catch (SQLException e) {

            log("Error cancelling event registration.", e);

            out.println("<h3>Cancellation failed. Please try again.</h3>");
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
