package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.User;

public class TestUser {

	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		User u1 = (User) ctx.getBean("user");
		System.out.println(u1);
		u1.m1();
		System.out.println(u1.m2(20));

	}

}
