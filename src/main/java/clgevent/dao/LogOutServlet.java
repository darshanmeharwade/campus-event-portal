
package clgevent.dao;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LogoutServlet")
public class LogOutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        response.setContentType("text/html;charset=UTF-8");

        response.getWriter().println(
            "<html><body style='font-family:Arial;"
            + "text-align:center;padding:40px;'>"
            + "<h2>Logged Out Successfully!</h2>"
            + "<a href='Login.jsp'>Login Again</a>"
            + "<br><br><a href='index.jsp'>Back to Home</a>"
            + "</body></html>");
    }
}
