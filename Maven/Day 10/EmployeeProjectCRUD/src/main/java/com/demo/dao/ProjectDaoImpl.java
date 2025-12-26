package com.demo.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Project;

public class ProjectDaoImpl implements ProjectDao{
	static SessionFactory sf=null;
	static {
		try {
            Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
            sf = cfg.buildSessionFactory();
            
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
	}
	
	public void save(Project p) {
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		s.save(p);
		tr.commit();
		s.close();
		
	}
	
	
	
	
}
