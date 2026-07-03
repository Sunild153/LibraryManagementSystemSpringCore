package com.infy.LibraryManagementSystemSpringCore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.infy.LibraryManagementSystemSpringCore.dao.BookDAOImpl;
import com.infy.LibraryManagementSystemSpringCore.service.DBConnection;
import com.infy.LibraryManagementSystemSpringCore.util.LibraryUtil;

@Configuration
@ComponentScan
public class LibraryConfig {

	public LibraryConfig() {
		System.out.println("inside configuration");
		// TODO Auto-generated constructor stub
	}
	
	@Profile("mysql")
	@Bean
	LibraryUtil getLibraryUtil() {
		return new LibraryUtil();
	}
	@Bean
	 BookDAOImpl getBookDAOImpl() {
		return new BookDAOImpl();
	}
 
}
