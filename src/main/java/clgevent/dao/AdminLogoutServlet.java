
package clgevent.dao;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AdminLogoutServlet")
public class AdminLogoutServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equals(session.getAttribute("adminRole"))) {

            response.sendRedirect(
                request.getContextPath() + "/AdminLogin.jsp"
            );
            return;
        }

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

        session.invalidate();

        response.sendRedirect(
            request.getContextPath() + "/AdminLogin.jsp"
        );
    }
}
