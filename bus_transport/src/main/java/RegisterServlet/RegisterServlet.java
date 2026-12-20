
package RegisterServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String regno = request.getParameter("regno");
        String email = request.getParameter("email");
        String route = request.getParameter("route");
        String stop = request.getParameter("stop");
        String time = request.getParameter("time");
        String pass = request.getParameter("pass");
        String comments = request.getParameter("comments");

        String[] facilities =
                request.getParameterValues("facilities");

        String facilityList;

        if (facilities == null || facilities.length == 0) {
            facilityList = "Not specified";
        } else {
            facilityList = String.join(", ", facilities);
        }

        out.println("<html><head><title>Registration Details</title></head><body>");

        out.println("<h2>Bus Pass Registration Details</h2>");

        out.println("<table border='1' cellpadding='10'>");

        show(out, "Passenger Name", name);
        show(out, "Register Number", regno);
        show(out, "Email", email);
        show(out, "Bus Route", route);
        show(out, "Boarding Stop", stop);
        show(out, "Boarding Time", time);
        show(out, "Pass Type", pass);
        show(out, "Facilities", facilityList);
        show(out, "Comments", comments);

        out.println("</table>");

        out.println("<p>Request Method: POST</p>");

        out.println("<hr>");

        out.println("<footer>");
        out.println("Register Number: 23<br>");
        out.println("Server Time: " + new Date());
        out.println("</footer>");

        out.println("</body></html>");
    }

    private void show(PrintWriter out,
                      String field, String value) {

        if (value == null || value.trim().isEmpty()) {
            value = "Not specified";
        }

        out.println("<tr><td>" + field +
                    "</td><td>" + value + "</td></tr>");
    }
}
