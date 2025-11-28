package com.servlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBC1 {
	
	public static void insert(String name, String email, String password) {
		
		String url = "jdbc:mysql://localhost:3306/abc";
		String userName = "root";  
		String ps = "Imjeeva@888";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url, userName, ps);
			PreparedStatement pstm = connection.prepareStatement("INSERT INTO new_table (name, email, password) values (? ,?, ?)");
			pstm.setString(1, name);
			pstm.setString(2, email);
			pstm.setString(3, password);
			int i = pstm.executeUpdate();
			System.out.println(i);
			  
			
		} catch (Exception e) {
			e.printStackTrace();
		} 
		
		
		
	}

}
