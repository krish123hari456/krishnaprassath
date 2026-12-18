package in.kce.wad.servlet;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
    private static final String REG_NO = "YOUR_FULL_REG_NO";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        User u = new User();
        u.setUsername(request.getParameter("username"));
        u.setEmail(request.getParameter("email"));
        u.setPassword(request.getParameter("password"));

        UserDAO dao = new UserDAO();
        if (dao.register(u)) {
            out.println("<h3>Sign-up successful!</h3>");
            out.println("<a href='login.html'>Proceed to Login</a>");
        } else {
            out.println("<h3 style='color:red;'>Username already exists or DB error.</h3>");
            out.println("<a href='signup.html'>Try again</a>");
        }
        out.println("<hr><small>Student: " + REG_NO + " | Server time: " + new Date() + "</small>");
    }
}