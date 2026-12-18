package in.kce.wad.servlet;

import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Step1Servlet")
public class Step1Servlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String donorName = request.getParameter("donorName");
        String bloodGroup = request.getParameter("bloodGroup");

        HttpSession session = request.getSession(true);
        session.setAttribute("donorName", donorName);
        session.setAttribute("bloodGroup", bloodGroup);

        RequestDispatcher rd = request.getRequestDispatcher("rate.html");
        rd.forward(request, response);
    }
}