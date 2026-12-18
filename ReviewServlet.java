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

@WebServlet("/ReviewServlet")
public class ReviewServlet extends HttpServlet {
    private static final String REG_NO = "YOUR_FULL_REG_NO"; // Replace with your register number

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("donorName") == null) {
            out.println("<h3>Session expired - start again</h3>");
            out.println("<a href='step1.html'>Go to Step 1</a>");
            out.println("<hr><small>Student: " + REG_NO + " | Server time: " + new Date() + "</small>");
            return;
        }

        String staff = request.getParameter("staff");
        String hygiene = request.getParameter("hygiene");
        String speed = request.getParameter("speed");

        session.setAttribute("staff", staff);
        session.setAttribute("hygiene", hygiene);
        session.setAttribute("speed", speed);

        out.println("<!DOCTYPE html><html><head><title>Your Donation Feedback</title>");
        out.println("<style>body{font-family:Arial;background:#f4f6f9;padding:30px;}");
        out.println(".card{background:#fff;max-width:480px;margin:auto;padding:24px;border-radius:8px;box-shadow:0 2px 8px rgba(0,0,0,0.1);}");
        out.println("table{width:100%;border-collapse:collapse;}th,td{border:1px solid #ccc;padding:8px;text-align:left;}");
        out.println("th{background:#dce6f1;}footer{margin-top:16px;font-size:12px;color:#666;border-top:1px solid #ddd;padding-top:8px;}</style></head><body>");
        out.println("<div class='card'><h2>Your Blood Donation Feedback</h2><table>");
        out.println("<tr><th>Donor</th><td>" + session.getAttribute("donorName") + "</td></tr>");
        out.println("<tr><th>Blood Group</th><td>" + session.getAttribute("bloodGroup") + "</td></tr>");
        out.println("<tr><th>Staff Support</th><td>" + session.getAttribute("staff") + "</td></tr>");
        out.println("<tr><th>Hygiene</th><td>" + session.getAttribute("hygiene") + "</td></tr>");
        out.println("<tr><th>Process Speed</th><td>" + session.getAttribute("speed") + "</td></tr>");
        out.println("<tr><th>Session ID</th><td>" + session.getId() + "</td></tr></table>");
        out.println("<p><a href='ReviewServlet'>Logout</a></p>");
        out.println("<footer>Student: " + REG_NO + " | Server time: " + new Date() + "</footer></div></body></html>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        out.println("<h3>You have logged out</h3>");
        out.println("<a href='step1.html'>Start again</a>");
        out.println("<hr><small>Student: " + REG_NO + " | Server time: " + new Date() + "</small>");
    }
}