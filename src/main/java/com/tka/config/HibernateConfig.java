package com.tka.config;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.tka.entity.BankAccount;



public class HibernateConfig {
 
//	public static Session getSession() {
//		 Configuration config=new Configuration();
//		 config.configure();
//		 
//		 config.addAnnotatedClass(BankAccount.class);
//		 
//		 SessionFactory sf = config.buildSessionFactory();
//		 Session session = sf.openSession();
//		 return session;
//	}

	public static SessionFactory getSessionFactory() {
		
		 Configuration config=new Configuration();
		 config.configure();
		 
		 config.addAnnotatedClass(BankAccount.class);
		 
		 SessionFactory sf = config.buildSessionFactory();
		 Session session = sf.openSession();
		 return sf;
	}
}
