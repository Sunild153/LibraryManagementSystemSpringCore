package com.infy.LibraryManagementSystemSpringCore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.infy.LibraryManagementSystemSpringCore.model.Book;
import com.infy.LibraryManagementSystemSpringCore.service.DBConnection;
import com.infy.LibraryManagementSystemSpringCore.util.LibraryUtil;
import com.mysql.cj.xdevapi.Statement;

@Component
public class BookDAOImpl implements BookDAO {

	@Autowired
	LibraryUtil libraryUtil;
	 
	
	@Override
	public Book fetchBook() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void insertBook(Connection connection) throws SQLException {
		String  insertQuery= "insert into Book (bookID,bookName,author,noOfBooksAvailable) VALUES (?, ?, ?, ?)";
 
		PreparedStatement preparedStatement =    connection.prepareStatement(insertQuery);
		// TODO Auto-generated method stub
		preparedStatement.setInt(1, 2);
		preparedStatement.setString(2, "Gopi's go out");
		preparedStatement.setString(3, "Sudha Murty");
		preparedStatement.setInt(4, 5);
		
		int executeUpdate = preparedStatement.executeUpdate();
		System.out.println("post insert" + executeUpdate);
	}

	@Override
	public Book returnBook() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void DeleteBook() {
		// TODO Auto-generated method stub
		
	}

 

}
