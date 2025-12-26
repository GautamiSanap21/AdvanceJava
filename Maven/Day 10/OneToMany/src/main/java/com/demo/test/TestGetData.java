package com.demo.test;

import org.hibernate.Session;

import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Department;
import com.demo.beans.Employee;

public class TestGetData {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		Department d1 = s.get(Department.class, 1);
//		System.out.println(d1.getEset());
		
		Employee e1 = s.get(Employee.class, 2);
		System.out.println("====");
		System.out.println(e1);
		System.out.println(e1.getDept());

		
		
		tr.commit();
		s.close();
		sf.close();

	}

}
