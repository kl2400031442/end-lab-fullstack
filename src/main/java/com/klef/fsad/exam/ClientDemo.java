package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		SessionFactory sf = new Configuration().configure().buildSessionFactory();
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();

		Booking b1 = new Booking(301,"Ravi","2026-05-02","Confirmed",5000,"Hyderabad");
		Booking b2 = new Booking(302,"Sita","2026-05-03","Pending",3500,"Vijayawada");

		session.save(b1);
		session.save(b2);

		System.out.println("Inserted Successfully");

		Query<Booking> q = session.createQuery("from Booking where id>?1",Booking.class);
		q.setParameter(1,300);

		List<Booking> list = q.list();

		for(Booking b:list)
		{
			System.out.println(b);
		}

		tx.commit();
		session.close();
		sf.close();
	}
}