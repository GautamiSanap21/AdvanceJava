package com.demo.test;
import com.demo.beans.Product;
import com.demo.beans.User;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class TestUser {

	public static void main(String[] args) {
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session s = sf.openSession();
		Transaction tr = s.beginTransaction();
		
		//when we create new objects it will be in transient state
		User u1 = new User(1,"Gaurav", "Hegade", "gaurav@gmail.com");
		User u2 = new User(2,"Ganesh", "Gagare", "ganesh@gmail.com");
		User u3 = new User(3,"Ganesh", "Gagare", "ganesh@gmail.com");
		Product p1 = new Product(1, "Book", 12, 230);
		Product p2 = new Product(2, "Note Book", 16, 120);
		
		//and when we use that new objects in session the state of object will change from transient to persistent
		s.save(u1);
		s.save(u2);
		s.save(u3);
		s.save(p1);
		s.save(p2);
		
		
		tr.commit();
		s.close();
		sf.close();

	}

}
