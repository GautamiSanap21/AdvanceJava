package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Employee;
import com.demo.beans.Project;

public class TestGetData {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		Project p1 = s.get(Project.class, 3);
		System.out.println(p1);
		
//		Employee e1 = s.get(Employee.class, 2);
//		System.out.println(e1.getPset());
		tr.commit();
		s.close(); 
		sf.close();
	}

}
