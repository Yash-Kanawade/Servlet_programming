package com.tot;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import javax.annotation.*;

public class MarriageApp extends HttpServlet {
    @Override
    public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        PrintWriter pw = res.getWriter();
        res.setContentType("text/html");
        String name = req.getParameter("pname");
        int age = Integer.parseInt(req.getParameter("page"));
        pw.println("<html>");
        pw.println("<body>");
        if (age < 18) {
            pw.println("<h1 style = 'color:red; text-align:center;'>Not Eligible for vote </h1>");
        } else {
            pw.println("<h1 style = 'color:red; text-align:center;'>Eligible for vote </h1>");
        }
        pw.println("<a href='http://localhost:8080/MarriageApp/webb.html'> click me</a>");
        pw.println("</body>");
        pw.println("</html>");
        pw.close();
    }
}
