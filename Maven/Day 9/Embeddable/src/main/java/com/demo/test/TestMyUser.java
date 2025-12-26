package com.demo.test;

import com.demo.beans.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestMyUser {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		Address a1 = new Address(1,"S.B.Road","Pune","411016");
		User u1 = new User(1, "Abc", "987654321", a1);
		User u2 = new User(2, "Def", "91234567", a1);
		
		s.save(u1);
		s.save(u2);
		
		tr.commit();
		s.close();
		sf.close();
	}

}
