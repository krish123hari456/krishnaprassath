package in.kce.wad.servlet;

import in.kce.wad.dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final String REG_NO = "YOUR_FULL_REG_NO";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();
        if (dao.login(username, password)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("user", username);
            response.sendRedirect("WelcomeServlet");
        } else {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<div style='font-family:Arial;max-width:420px;margin:30px auto;padding:24px;border:1px solid #ccc;border-radius:8px;'>");
            out.println("<p style='color:red;font-weight:bold;'>Invalid username or password. Please try again.</p>");
            out.println("<a href='login.html'>Back to Login</a>");
            out.println("<hr><small>Student: " + REG_NO + " | Server time: " + new Date() + "</small></div>");
        }
    }
}