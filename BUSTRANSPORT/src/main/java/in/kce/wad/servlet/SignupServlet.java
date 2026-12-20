
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import in.kce.wad.model.User;
import in.kce.wad.dao.UserDAO;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String email = request.getParameter("email");

        User u = new User(username, password, email);

        UserDAO dao = new UserDAO();

        boolean result = dao.register(u);

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        if (result) {

            out.println("<h2>Registration Successful!</h2>");

            out.println("<p>Welcome " + username + "</p>");

            out.println("<a href='login.html'>Login Now</a>");

        } else {

            out.println("<h2>Registration Failed!</h2>");

            out.println("<p>Username already exists or database error.</p>");

            out.println("<a href='signup.html'>Try Again</a>");
        }

        out.println("<hr>");

        out.println("Register Number: 23<br>");

        out.println("Server Time: " + new Date());

        out.println("</body></html>");
    }
}
