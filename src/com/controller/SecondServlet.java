package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SecondServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("this method of second servlet..");
		
		String t1 = req.getParameter("t1");
		String t2 = req.getParameter("t2");
		String b1 = req.getParameter("b1");
		/*
		 * System.out.println(t1); System.out.println(t2); System.out.println(b1);
		 */
		
		PrintWriter pw = resp.getWriter();
		pw.write("<html><body>");
		pw.write("<h1>SecondServlet</h1>");
		pw.write("<br>");
		pw.write("t1=" + t1);
		pw.write("<br>");
		pw.write("t2=" + t2);
		pw.write("<br>");
		pw.write("b1=" + b1);
		pw.write("</html></body>");
		
	}
}
