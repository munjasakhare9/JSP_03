package com.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class FirstServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("this is first servlet...");

		PrintWriter pw = resp.getWriter();

		pw.write("<html><body>");
		pw.write("<h1>FirstServlet</h1>");
		pw.write("<form action='req2' method='get'>");
		pw.write("Value1:<input type='type' name='t1'>");
		pw.write("<br><br>");

		pw.write("Value2:<input type='type' name='t2'>");
		pw.write("<br><br>");

		pw.write("<input type='submit' name='b1' value='send'>");
		pw.write("</form>");
		pw.write("</html></body>");
	}

}
