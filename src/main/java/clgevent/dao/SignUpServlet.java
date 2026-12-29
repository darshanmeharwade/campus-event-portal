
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

@WebServlet("/SignupServlet")
public class SignUpServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String regNoText = request.getParameter("regNo");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            if (regNoText == null || name == null ||
                email == null || password == null ||
                name.trim().isEmpty() ||
                email.trim().isEmpty() ||
                password.isEmpty()) {

                response.getWriter().println(
                    "<h3>Please fill all the fields.</h3>"
                    + "<a href='Signup.jsp'>Try Again</a>");
                return;
            }

            int regNo = Integer.parseInt(regNoText.trim());

            if (regNo <= 0) {
                response.getWriter().println(
                    "<h3>Enter a valid registration number.</h3>");
                return;
            }

            String sql =
                "INSERT INTO USERS (REG_NO, NAME, EMAIL, PASSWORD) " +
                "VALUES (?, ?, ?, ?)";

            try (Connection con = DBconnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, regNo);
                ps.setString(2, name.trim());
                ps.setString(3, email.trim());
                ps.setString(4, password);

                ps.executeUpdate();
            }

            response.getWriter().println(
                "<html><body style='font-family:Arial;text-align:center;padding:40px;'>"
                + "<h2>Signup Successful!</h2>"
                + "<a href='Login.jsp'>Login Here</a><br><br>"
                + "<a href='index.jsp'>Back to Home</a>"
                + "</body></html>");

        } catch (NumberFormatException e) {

            response.getWriter().println(
                "<h3>Enter a valid registration number.</h3>"
                + "<a href='signup.jsp'>Try Again</a>");

        } catch (SQLException e) {

            log("Signup database error.", e);

            if (e.getErrorCode() == 1) {
                response.getWriter().println(
                    "<h3>Registration number or email already exists.</h3>"
                    + "<a href='Signup.jsp'>Try Again</a>");
            } else {
                response.getWriter().println(
                    "<h3>Signup failed. Please try again later.</h3>");
            }
        }
    }
}

