package com.demo.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Employee;

public class EmployeeDaoImpl implements EmployeeDao{

	private static SessionFactory sf;
	static {
		try {
            Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
            sf = cfg.buildSessionFactory();
            
        } catch (Throwable ex) {
            
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
	}
	
	public boolean save(Employee e) {
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		s.saveOrUpdate(e);
		tr.commit();
		s.close();
		return true;
	}

}
