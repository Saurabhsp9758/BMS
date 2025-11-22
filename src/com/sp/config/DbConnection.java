package com.sp.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	
	public static Connection getConnection() {
		
		Connection con = null;
		
		try {
		// step 1: Load Database Driver Class.
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// step 2; Establish Database Connection.
		String url = "jdbc:mysql://localhost:3306/reg35";
		String user = "root";
		String pass = "root";
		
		con = DriverManager.getConnection(url, user, pass);
		}
		catch(ClassNotFoundException e) {
			System.out.println(e.getMessage());
		}
		catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		
		return con;
		
	}

}
