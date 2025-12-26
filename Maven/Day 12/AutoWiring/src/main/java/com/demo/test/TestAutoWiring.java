package com.demo.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.demo.beans.Address;
import com.demo.beans.Faculty;
import com.demo.beans.Skill;

public class TestAutoWiring {

	public static void main(String[] args) {
		ApplicationContext ctx = new ClassPathXmlApplicationContext("springconfig.xml");
		Faculty f1 = (Faculty) ctx.getBean("f1");
//		Skill s = (Skill) ctx.getBean("sk1");
//		Address a = (Address) ctx.getBean("add1");
//		f1.setSkill(s);
//		f1.setAddr(a);
		System.out.println(f1);
		
	}

}
