
package com.bus;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SaveServlet")
public class SaveServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");

        if (username == null ||
            !username.matches("[A-Za-z0-9]+")) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid username"
            );
            return;
        }

        Cookie userCookie =
                new Cookie("username", username);

        userCookie.setMaxAge(24 * 60 * 60);

        userCookie.setPath(request.getContextPath().isEmpty()
                ? "/" : request.getContextPath());

        response.addCookie(userCookie);

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2>Username Saved Successfully!</h2>");

        out.println("<p>Welcome " + username + "</p>");

        out.println("<a href='WelcomeServlet'>Welcome Page</a>");

        out.println("<hr>");

        out.println("Register Number: 23<br>");
        out.println("Server Time: " + new Date());

        out.println("</body></html>");
    }
}
