package com.infy.LibraryManagementSystemSpringCore.dao;

import java.sql.Connection;
import java.sql.SQLException;

import com.infy.LibraryManagementSystemSpringCore.model.Book;
import com.infy.LibraryManagementSystemSpringCore.service.DBConnection;

public interface BookDAO {

	
	public Book fetchBook();

	public Book returnBook();
	public void DeleteBook();

	void insertBook( Connection connection) throws SQLException;
}
