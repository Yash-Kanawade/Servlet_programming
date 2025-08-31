package com.tot;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.*;

public class Country extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse res)throws ServletException , IOException
	{
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		String value = req.getParameter("name");
		Locale[] loc = Locale.getAvailableLocales();
		if(value.equalsIgnoreCase("country"))
		{
			for(Locale lcl :loc)
			{
				pw.println(lcl.getDisplayCountry());
				pw.println();
			}
		}
		else if(value.equalsIgnoreCase("language"))
		{
			for(Locale lcl : loc)
			{
				pw.println(lcl.getDisplayLanguage());
				pw.println();
			}
		}
		else if(value.equalsIgnoreCase("date_time"))
		{
			pw.println(LocalDateTime.now());
		}
	}
}
