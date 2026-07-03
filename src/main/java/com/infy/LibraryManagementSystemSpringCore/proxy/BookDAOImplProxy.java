package com.infy.LibraryManagementSystemSpringCore.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class BookDAOImplProxy implements InvocationHandler {

	//Proxy.
	
	@Override
	public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
		// TODO Auto-generated method stub
		method.invoke(method, args);
		return null;
	}
 
}
