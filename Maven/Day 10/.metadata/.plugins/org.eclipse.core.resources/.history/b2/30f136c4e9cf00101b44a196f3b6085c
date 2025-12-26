package com.demo.test;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Department;
import com.demo.beans.Employee;

public class TestDeptAndEmp {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		Department d1 = new Department(1, "Research", "Pune");
		Department d2 = new Department(2, "Development", "Pune");
		
		Employee e1 = new Employee(1, "a", 23, d1);
		Employee e2 = new Employee(2, "b", 24, d1);
		Employee e3 = new Employee(3, "c", 20, d1);
		Employee e4 = new Employee(4, "d", 22, d2);
		Employee e5 = new Employee(5, "e", 26, d2);
		
		Set<Employee> eset1 = new HashSet<Employee>();
		Set<Employee> eset2 = new HashSet<Employee>();
		eset1.add(e1);
		eset1.add(e2);
		eset1.add(e3);
		eset2.add(e4);
		eset2.add(e5);
		
		d1.setEset(eset1);
		d2.setEset(eset2);

		
		
		s.save(d1);
		s.save(d2);
		s.save(e1);
		s.save(e2);
		s.save(e3);
		s.save(e4);
		s.save(e5);

		
		
		tr.commit();
		s.close();
		sf.close();
		

	}

}
