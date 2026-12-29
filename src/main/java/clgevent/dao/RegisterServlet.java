
package clgevent.dao;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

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
            String regNoText = request.getParameter("regNo");
            String name = request.getParameter("name");
            String eventIdText = request.getParameter("eventId");
            String regDateText = request.getParameter("regDate");

            if (regNoText == null || name == null ||
                eventIdText == null || regDateText == null ||
                name.trim().isEmpty() || regDateText.isEmpty()) {

                out.println("<h3>Please fill all the fields.</h3>");
                return;
            }

            int regNo = Integer.parseInt(regNoText);
            int eventId = Integer.parseInt(eventIdText);
            Date regDate = Date.valueOf(regDateText);

            int loggedInRegNo = (Integer) session.getAttribute("regNo");
            String loggedInName = (String) session.getAttribute("name");

            if (loggedInName == null ||
                regNo != loggedInRegNo ||
                !name.trim().equalsIgnoreCase(loggedInName.trim())) {

                out.println("<h3>Registration details do not match your account.</h3>");
                return;
            }

            RegistrationDAO dao = new RegistrationDAO();

            String result = dao.registerStudent(
                    loggedInRegNo, loggedInName, eventId, regDate);

            out.println("<html><body style='font-family:Arial;text-align:center;padding:40px;'>");
            out.println("<h2>" + escapeHtml(result) + "</h2>");
            out.println("<a href='EventsServlet'>View Events</a><br><br>");
            out.println("<a href='MyRegistrationsServlet'>My Registrations</a><br><br>");
            out.println("<a href='index.jsp'>Home</a>");
            out.println("</body></html>");

        } catch (NumberFormatException e) {

            out.println("<h3>Enter valid registration and event numbers.</h3>");

        } catch (IllegalArgumentException e) {

            out.println("<h3>Please enter a valid registration date.</h3>");

        } catch (SQLException e) {

            e.printStackTrace();
            out.println("<h3>Registration failed due to a database error.</h3>");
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
