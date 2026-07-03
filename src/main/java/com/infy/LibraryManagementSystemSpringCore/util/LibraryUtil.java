package com.infy.LibraryManagementSystemSpringCore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.stereotype.Component;

@Component
public class LibraryUtil {
	public Connection getConnection() throws SQLException {
		//System.out.println("Before getting Connection::" );
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarymanagementdb", "root", "G@nesh@8985");
		System.out.println("inside Connection::"+connection);
		return connection;
	}
	
	public void closeConnection(Connection connection) throws SQLException {
		System.out.println("closing connection::" );
	 
		 connection.close();;
		
		
	}
}
