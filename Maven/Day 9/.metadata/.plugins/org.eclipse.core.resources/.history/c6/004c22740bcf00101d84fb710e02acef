package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.Address;
import com.demo.beans.User;

public class TestUser {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		Address a1 = new Address(1,"Pune", "8721");
		s.save(a1);
		
		User u1 = new User("abc", "def", "abc@gmail.com", a1);
		User u2 = new User("def", "ghi", "def@gmail.com", a1);
		s.save(u1);
		s.save(u2);
		tr.commit();
		s.close();
		sf.close();
		

	}

}
