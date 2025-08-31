package com.technorbit.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CapitalServlet extends HttpServlet 
{
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
    {
        res.setContentType("text/html");
        res.setCharacterEncoding("UTF-8");
        PrintWriter pw = res.getWriter();

        String stateParam = req.getParameter("State"); // Use "State" to match the form
        if (stateParam == null || stateParam.equals("-1")) {
            pw.println("<h1 style='color:red; text-align:center'>Please select[ a valid state.</h1>");
        } else {
            try {
                int stateIndex = Integer.parseInt(stateParam);

                String[] states = {
                    "Andhra Pradesh", "Arunachal Pradesh", "Assam", "Bihar", "Chhattisgarh",
                    "Goa", "Gujarat", "Haryana", "Himachal Pradesh", "Jharkhand",
                    "Karnataka", "Kerala", "Madhya Pradesh", "Maharashtra", "Manipur",
                    "Meghalaya", "Mizoram", "Nagaland", "Odisha", "Punjab",
                    "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana", "Tripura",
                    "Uttar Pradesh", "Uttarakhand", "West Bengal"
                };

                String[] capitals = {
                    "Amaravati", "Itanagar", "Dispur", "Patna", "Raipur",
                    "Panaji", "Gandhinagar", "Chandigarh", "Shimla", "Ranchi",
                    "Bengaluru", "Thiruvananthapuram", "Bhopal", "Mumbai", "Imphal",
                    "Shillong", "Aizawl", "Kohima", "Bhubaneswar", "Chandigarh",
                    "Jaipur", "Gangtok", "Chennai", "Hyderabad", "Agartala",
                    "Lucknow", "Dehradun", "Kolkata"
                };

                if (stateIndex >= 0 && stateIndex < states.length) {
                    pw.println("<h1 style='color:pink; text-align:center'>The capital of " 
                            + states[stateIndex] + " is " + capitals[stateIndex] + "</h1>");
                } else {
                    pw.println("<h1 style='color:red; text-align:center'>Invalid state index.</h1>");
                }
            } catch (NumberFormatException e) {
                pw.println("<h1 style='color:red; text-align:center'>Invalid input. Please enter a valid state index.</h1>");
            }
        }

        pw.println("<a href='http://localhost:8080/CapitalApp/page.html'>Return To Home Page</a>");
        pw.close();
    }   
}