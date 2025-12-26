package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.HelloWorld;
import com.demo.beans.User;

public class TestHelloWorld {

	public static void main(String[] args) {
		ApplicationContext ctx=new ClassPathXmlApplicationContext("springconfig.xml");		
	     HelloWorld hwbean=(HelloWorld) ctx.getBean("hw");
	     System.out.println(hwbean.helloWorld());
	     
		User u1 = (User) ctx.getBean("u1");
		System.out.println(u1);
		System.out.println(u1.getEmail());
		
		User u2 = (User) ctx.getBean("u2");
		System.out.println(u2);
		

	}

}
