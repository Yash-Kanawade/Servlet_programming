package com.tot;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;

import java.io.PrintWriter;
import java.util.*;
import javax.servlet.*;

public class Lifecycleservlet extends HttpServlet{
	static {
		System.out.println("Lifecycleservlet");
	}
	Lifecycleservlet()
	{
		System.out.println("0 parameter lc constructor");
	}
	public void init(ServletConfig cfg)
	{
		System.out.println("life cycle init");
	}
	protected void service(HttpServletRequest req , HttpServletResponse res)throws ServletException,IOException;
	{
		System.out.println("Lc services method");
		res.setContentType("text/html");
		PrintWriter pw = res.getWriter();
		pw.println("Something");
	}

}
