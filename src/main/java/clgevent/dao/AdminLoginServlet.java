
package clgevent.dao;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.UUID;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/AdminLogin.jsp")
               .forward(request, response);
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (username == null || username.trim().isEmpty() ||
            password == null || password.isEmpty()) {

            request.setAttribute(
                "errorMessage",
                "Please enter username and password."
            );

            request.getRequestDispatcher("/AdminLogin.jsp")
                   .forward(request, response);
            return;
        }

        char[] passwordArray = password.toCharArray();

        try {

            AdminDAO dao = new AdminDAO();

            boolean valid =
                dao.validateAdmin(username, passwordArray);

            if (valid) {

                HttpSession oldSession =
                    request.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                HttpSession session =
                    request.getSession(true);

                session.setAttribute(
                    "adminUsername", username.trim()
                );

                session.setAttribute("adminRole", "ADMIN");

                session.setMaxInactiveInterval(20 * 60);
                
                session.setAttribute("adminCsrfToken", UUID.randomUUID().toString());

                response.sendRedirect(
                    request.getContextPath() +
                    "/AdminDashboard.jsp"
                );

            } else {

                request.setAttribute(
                    "errorMessage",
                    "Invalid admin username or password."
                );

                request.getRequestDispatcher("/AdminLogin.jsp")
                       .forward(request, response);
            }

        } catch (SQLException e) {

            log("Admin login database error.", e);

            request.setAttribute(
                "errorMessage",
                "Login failed. Please try again."
            );

            request.getRequestDispatcher("/AdminLogin.jsp")
                   .forward(request, response);

        } finally {

            Arrays.fill(passwordArray, '\0');
        }
    }
}
