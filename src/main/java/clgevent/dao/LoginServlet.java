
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

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String regNoText = request.getParameter("regNo");
        String password = request.getParameter("password");

        try {
            if (regNoText == null || regNoText.trim().isEmpty()
                    || password == null || password.isEmpty()) {

                response.getWriter().println(
                    "<h3>Please enter registration number and password.</h3>"
                    + "<a href='Login.jsp'>Try Again</a>");
                return;
            }

            int regNo = Integer.parseInt(regNoText.trim());

            String sql =
                "SELECT NAME FROM USERS WHERE REG_NO = ? AND PASSWORD = ?";

            try (Connection con = DBconnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, regNo);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String name = rs.getString("NAME");

                        HttpSession oldSession = request.getSession(false);

                        if (oldSession != null) {
                            oldSession.invalidate();
                        }

                        HttpSession session = request.getSession(true);
                        session.setAttribute("regNo", regNo);
                        session.setAttribute("name", name);

                        response.getWriter().println(
                            "<html><body style='font-family:Arial;"
                            + "text-align:center;padding:40px;'>"
                            + "<h2>Login Successful!</h2>"
                            + "<p>Welcome, " + escapeHtml(name) + "</p>"
                            + "<a href='index.jsp'>Go to Home</a>"
                            + "</body></html>");

                    } else {

                        response.getWriter().println(
                            "<h2>Invalid registration number or password.</h2>"
                            + "<a href='Login.jsp'>Try Again</a>");
                    }
                }
            }

        } catch (NumberFormatException e) {

            response.getWriter().println(
                "<h3>Please enter a valid registration number.</h3>"
                + "<a href='Login.jsp'>Try Again</a>");

        } catch (SQLException e) {

            log("Login database error.", e);

            response.getWriter().println(
                "<h3>Login failed. Please try again later.</h3>"
                + "<a href='Login.jsp'>Try Again</a>");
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
