package com.infy.LibraryManagementSystemSpringCore;

import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.SQLException;

import org.springframework.cglib.proxy.Enhancer;
import org.springframework.cglib.proxy.InvocationHandler;
import org.springframework.cglib.proxy.MethodInterceptor;
import org.springframework.cglib.proxy.MethodProxy;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.infy.LibraryManagementSystemSpringCore.config.LibraryConfig;
import com.infy.LibraryManagementSystemSpringCore.dao.BookDAOImpl;
import com.infy.LibraryManagementSystemSpringCore.service.DBConnection;
import com.infy.LibraryManagementSystemSpringCore.util.LibraryUtil;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws SQLException
    {
    	System.out.println( "inside main method" );
        AnnotationConfigApplicationContext applicationContex = new AnnotationConfigApplicationContext(LibraryConfig.class);
        System.out.println("before geting bean");
        String[] beanDefinitionNames = applicationContex.getBeanDefinitionNames();
        for(String str : beanDefinitionNames) {
        	System.out.println("str::::"+str);
        }
        LibraryUtil dbconnectionBean = applicationContex.getBean(LibraryUtil.class);
        
        BookDAOImpl bookDAOImpl = applicationContex.getBean(BookDAOImpl.class);
        Connection connection =  dbconnectionBean.getConnection();
         
        Connection dbconnect = null;
        Enhancer enhancer = new Enhancer();
       enhancer.setSuperclass(BookDAOImpl.class);
       enhancer.setCallback(new MethodInterceptor() {
		
		@Override
		public Object intercept(Object obj, Method method, Object[] args, MethodProxy proxy) throws Throwable {
			//dbconnect = dbconnectionBean.getConnection();
			System.out.println("Before method intercentor");
			Object invoke = proxy.invokeSuper(obj, args);
			System.out.println("After method interceptor invoke:" + invoke);
			 //connection.closeConnection();
			return invoke;
		}
	}); 
       BookDAOImpl bookImplProxy = (BookDAOImpl)enhancer.create();
       bookImplProxy.insertBook(connection);
    }
    
    
    
}
