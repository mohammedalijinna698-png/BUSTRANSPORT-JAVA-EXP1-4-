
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

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();

        String username = null;
        int visits = 0;

        if (cookies != null) {

            for (Cookie c : cookies) {

                if ("username".equals(c.getName())) {
                    username = c.getValue();
                }

                if ("visits".equals(c.getName())) {

                    try {
                        visits = Integer.parseInt(c.getValue());
                    } catch (NumberFormatException e) {
                        visits = 0;
                    }
                }
            }
        }

        out.println("<html><body>");

        if (username != null) {

            visits++;

            Cookie visitCookie =
                    new Cookie("visits",
                            String.valueOf(visits));

            visitCookie.setMaxAge(24 * 60 * 60);

            visitCookie.setPath(
                request.getContextPath().isEmpty()
                ? "/" : request.getContextPath()
            );

            response.addCookie(visitCookie);

            out.println("<h2>Welcome back, " +
                        username + "!</h2>");

            out.println("<p>You have visited this page " +
                        visits + " times.</p>");

        } else {

            out.println("<h2>Hello, Guest!</h2>");

            out.println("<a href='name.html'>Enter Username</a>");
        }

        out.println("<hr>");

        out.println("Register Number: 23<br>");
        out.println("Server Time: " + new Date());

        out.println("</body></html>");
    }
}
