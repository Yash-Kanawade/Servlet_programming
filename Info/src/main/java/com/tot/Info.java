package com.tot;

import java.io.PrintWriter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Info extends HttpServlet{
	public void doPost(HttpServletRequest req , HttpServletResponse res)throws ServletException , IOException
	{
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html);
		String name = req.getParameter("pname");
		String sage = req.getParamter("page");
		String mobile = req.getParameter("pmobile");
		
		String vflag = req.getParameter("validate_flag");
		int age = -1;
		if(vflag.equalsIgnoreCase("false"))
		{
			List<string> errlist = new ArrayList();
			if(name == null || name.length() == 0 || name.equalsIgnoreCase(""))
			{
				errlist.add("Name should be not empty");
			}
			if(sage == null)
			{
				errlist.add("Age should not be empty");
			}
			else
			{
				try
				{
					age = Interger.parseInt(sage);
					if(age <= 0 || age >= 100)
					{
						errlist.add("Age should be positive and less than 100");
					}
				}
				catch(NumberFormatException nfe)
				{
					errlist.add("age should be numeric");
				}
			}
			if(mobile == null || mobile.length() != 10)
			{
				errlist.add("Mobile number should be 10 digit");
			}
			
			if(errlist.size() > 0)
			{
				pw.println("<ul style='color:red'>");
				for(String err:errlist)
				{
					pw.println("<li>+error+</li>");
				}
				pw.println("</ul>");
				pw.println("<a href = http://localhost:8080/Info/page.html>Home</a>");
				return;
			}
		}
		if(age<18)
		{
			pw.println<"<h1 style='color:green; text-align:center'>Mr/Mrs."+name+"You are not eligibile for marriage</h1>");
		}
		else
		{
			pw.println("<h1 style='color:green ; text-align:center'>Mr/Mrs."+name+"You are not eligible for marriage");
		}
		pw.close();
	}
}
