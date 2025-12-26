package com.demo.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.demo.beans.User;
import com.demo.beans.Product;

public class UserGetData {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		
		//to print the user data
		User u1 = s.get(User.class, 1);
		User u2 = s.get(User.class, 2);
		System.out.println(u1);
		System.out.println(u2);
		
		//to print the product data
		Product p1 = s.get(Product.class, 1);
		System.out.println(p1);

		
		
		tr.commit();
		s.close();
		sf.close();
		

	}

}
