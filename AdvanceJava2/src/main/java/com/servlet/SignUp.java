package com.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class SignUp extends HttpServlet {
	
	
	
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String name= req.getParameter("name");
		String email= req.getParameter("email");
		String ps = req.getParameter("password");
		
		
		System.out.println("From signup class");
		System.out.println(name);
		System.out.println(email);
		System.out.println(ps);
		
		JDBC1.insert(name, email, ps);  
		
	}
}
