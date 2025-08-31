package com.tot;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class TestServlet extends HttpServlet{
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
