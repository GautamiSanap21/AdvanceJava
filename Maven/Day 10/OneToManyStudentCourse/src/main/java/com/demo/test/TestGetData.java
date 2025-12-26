package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Course;
import com.demo.beans.Student;

public class TestGetData {

	public static void main(String[] args) {
		SessionFactory sf=new Configuration().configure().buildSessionFactory();
		Session session=sf.getCurrentSession();
		Transaction tr=session.beginTransaction();
		System.out.println("before get");
		Course d=session.get(Course.class, 12);
		
		System.out.println("after get");
		System.out.println("-----------------------");
		System.out.println(d);
		System.out.println("before get employee");
		Student s=session.load(Student.class, 1);
		System.out.println("after get employee");
		System.out.println(s);
		System.out.println(s.getCourse().getCname());
		
		

	}

}
