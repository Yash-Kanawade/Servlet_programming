package com.great;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.time.LocalDateTime;

public class Greeting extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        String name = req.getParameter("name");
        LocalDateTime now = LocalDateTime.now();
        int hour = now.getHour();

        pw.println("<html><body>");
        if (name == null || name.trim().isEmpty()) {
            pw.println("<h1>Please enter your name.</h1>");
        } else {
            if (hour < 12)
                pw.println("<h1>Good morning, " + name + "!</h1>");
            else if (hour >= 12 && hour < 16)
                pw.println("<h1>Good afternoon, " + name + "!</h1>");
            else if (hour >= 16 && hour < 20)
                pw.println("<h1>Good evening, " + name + "!</h1>");
            else
                pw.println("<h1>Good night, " + name + "!</h1>");
        }
        pw.println("</body></html>");
        pw.close();
    }
}
