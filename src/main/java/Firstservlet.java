import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Firstservlet")
public class Firstservlet extends HttpServlet {

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();

        if (Integer.parseInt(request.getParameter("formno")) == 1) {
            String fname = request.getParameter("fname").trim();
            String lname = request.getParameter("lname").trim();

            session.setAttribute("fname", fname);
            session.setAttribute("lname", lname);

            response.sendRedirect("./Second.html");
        }
    }
}