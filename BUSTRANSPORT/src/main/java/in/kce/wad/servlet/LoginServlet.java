
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        boolean result = dao.login(username, password);

        if (result) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            response.setContentType("text/html;charset=UTF-8");

            PrintWriter out = response.getWriter();

            out.println("<html><body>");

            out.println("<h2>Login Failed!</h2>");

            out.println("<p style='color:red'>Invalid username or password!</p>");

            out.println("<a href='login.html'>Try Again</a>");

            out.println("<br><br>");

            out.println("<a href='signup.html'>Create Account</a>");

            out.println("<hr>");

            out.println("Register Number: 23<br>");

            out.println("Server Time: " + new Date());

            out.println("</body></html>");
        }
    }
}
