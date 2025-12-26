package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.Order;

public class TestCollection {

	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		Order o1 = (Order) ctx.getBean("o1");
		System.out.println(o1);
		Order o2 = (Order) ctx.getBean("o2");
		System.out.println(o2);
		((ClassPathXmlApplicationContext)ctx).close();

	}

}
