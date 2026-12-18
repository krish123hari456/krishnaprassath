package in.kce.wad.servlet;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;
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

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {
    private static final String REG_NO = "YOUR_FULL_REG_NO";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String loggedUser = (String) session.getAttribute("user");
        List<User> users = new UserDAO().getAllUsers();

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html><head><title>Welcome</title>");
        out.println("<style>body{font-family:Arial;background:#f4f6f9;padding:30px;}");
        out.println(".card{background:#fff;max-width:600px;margin:auto;padding:24px;border-radius:8px;box-shadow:0 2px 8px rgba(0,0,0,0.1);}");
        out.println("table{width:100%;border-collapse:collapse;margin-top:12px;}th,td{border:1px solid #ccc;padding:8px;text-align:left;}");
        out.println("th{background:#dce6f1;}footer{margin-top:16px;font-size:12px;color:#666;border-top:1px solid #ddd;padding-top:8px;}</style></head><body>");
        out.println("<div class='card'><h2>Welcome, " + loggedUser + "!</h2>");
        out.println("<p style='color:green;font-weight:bold;'>Login successful.</p>");
        out.println("<h3>Registered Blood Bank Users</h3>");
        out.println("<table><tr><th>ID</th><th>Username</th><th>Email</th><th>Created</th></tr>");
        for (User u : users) {
            out.println("<tr><td>" + u.getId() + "</td><td>" + u.getUsername() + "</td><td>"
                    + u.getEmail() + "</td><td>" + u.getCreatedAt() + "</td></tr>");
        }
        out.println("</table><p><a href='WelcomeServlet?action=logout'>Logout</a></p>");
        out.println("<footer>Student: " + REG_NO + " | Server time: " + new Date() + "</footer></div></body></html>");

        if ("logout".equals(request.getParameter("action"))) {
            session.invalidate();
        }
    }
}