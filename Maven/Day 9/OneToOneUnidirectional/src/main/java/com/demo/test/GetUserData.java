package com.demo.test;

import com.demo.beans.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.User;

public class GetUserData {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		User u1 =  s.get(User.class, 9);
		System.out.println(u1.getFname());
		System.out.println(u1.getAddress());
		System.out.println(u1.getAddress().getCity());
//		System.out.println(a1);
//		System.out.println(u1);
		tr.commit();
		s.close();
		sf.close();

	}

}
