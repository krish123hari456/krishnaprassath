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

@WebServlet("/WelcomeCookieServlet")
public class WelcomeCookieServlet extends HttpServlet {
    private static final String REG_NO = "YOUR_FULL_REG_NO"; // Replace with your register number

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String username = null;
        int visits = 0;

        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("username".equals(c.getName())) {
                    username = c.getValue();
                } else if ("visits".equals(c.getName())) {
                    visits = Integer.parseInt(c.getValue());
                }
            }
        }

        out.println("<!DOCTYPE html><html><head><title>Welcome Back</title></head><body style='font-family:Arial;padding:30px;'>");
        if (username == null) {
            out.println("<h2>Hello, Guest!</h2>");
            out.println("<a href='name.html'>Enter your name</a>");
        } else {
            visits++;
            Cookie visitCookie = new Cookie("visits", String.valueOf(visits));
            response.addCookie(visitCookie);

            out.println("<h2>Welcome back, " + username + "!</h2>");
            out.println("<p>You have visited this page " + visits + " times.</p>");
        }
        out.println("<hr><small>Student: " + REG_NO + " | Server time: " + new Date() + "</small>");
        out.println("</body></html>");
    }
}