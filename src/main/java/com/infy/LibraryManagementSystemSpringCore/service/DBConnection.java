package com.infy.LibraryManagementSystemSpringCore.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.stereotype.Component;

//@Component
public class DBConnection {
	
	public Connection getConnection() throws SQLException {
		System.out.println("Before getting Connection::" );
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymanagementdb", "root", "G@nesh@8985");
		System.out.println("Connection::"+connection);
		return connection;
		
		
	}

}
