package com.demo.test;

import java.util.HashSet;
import java.util.Set;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Employee;
import com.demo.beans.Project;

public class TestManyToMany {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		Employee e1 = new Employee(1, "a", 20000);
		Employee e2 = new Employee(2, "b", 25000);
		Employee e3 = new Employee(3, "c", 30000);
		Employee e4 = new Employee(4, "d", 23000);
		Employee e5 = new Employee(5, "e", 40000);

		s.save(e1);
		s.save(e2);
		s.save(e3);
		s.save(e4);
		s.save(e5);
		
		Set<Employee> eset1 = new HashSet<Employee>();
		eset1.add(e1);
		eset1.add(e2);
		eset1.add(e3);
		Set<Employee> eset2 = new HashSet<Employee>();
		eset2.add(e3);
		eset2.add(e4);
		eset2.add(e5);
		
		Project p1 = new Project(1, "proj1", 1, eset1);
		Project p2 = new Project(2, "proj2", 2, eset2);
		Project p3 = new Project(3, "proj3", 1, eset1);
		
//		Set<Project> pset1 = new HashSet<Project>();
//		pset1.add(p1);
//		pset1.add(p2);
//		e1.setPset(pset1);
//		
//		Set<Project> pset2 = new HashSet<Project>();
//		pset2.add(p1);
//		pset2.add(p3);
//		e2.setPset(pset2);
//		e3.setPset(pset2);
//		
//		Set<Project> pset3=new HashSet<Project>();
//		pset3.add(p2);
//		e4.setPset(pset3);
//		e5.setPset(pset3);
		
		s.save(p1);
		s.save(p2);
		s.save(p3);
		
		tr.commit();
		s.close();
		sf.close();
	}

}
