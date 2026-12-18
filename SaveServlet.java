package in.kce.wad.servlet;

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
    private static final String REG_NO = "YOUR_FULL_REG_NO"; // Replace with your register number

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        Cookie c = new Cookie("username", username);
        response.addCookie(c);

        out.println("<h3>Saved username cookie for " + username + "</h3>");
        out.println("<a href='WelcomeCookieServlet'>Go to Welcome Page</a>");
        out.println("<hr><small>Student: " + REG_NO + " | Server time: " + new Date() + "</small>");
    }
}