
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // LOGOUT

        if ("logout".equals(request.getParameter("action"))) {

            if (session != null) {
                session.invalidate();
            }

            response.sendRedirect("login.html");
            return;
        }

        // CHECK SESSION

        if (session == null ||
            session.getAttribute("username") == null) {

            response.sendRedirect("login.html");
            return;
        }

        String username =
            (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();

        List<User> users = dao.getAllUsers();

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2>Welcome " + username + "!</h2>");

        out.println("<h3 style='color:green'>Login Successful!</h3>");

        out.println("<h3>Registered Bus Passengers</h3>");

        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        for (User u : users) {

            out.println("<tr>");

            out.println("<td>" + u.getId() + "</td>");

            out.println("<td>" + u.getUsername() + "</td>");

            out.println("<td>" + u.getEmail() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br>");

        out.println("<a href='WelcomeServlet?action=logout'>Logout</a>");

        out.println("<hr>");

        out.println("Register Number: 23<br>");

        out.println("Server Time: " + new Date());

        out.println("</body></html>");
    }
}
