package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.model.Admin;

@Component
public class AdminDao {

	@Autowired
	SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}
	
	@Transactional
	public void saveAdmin(Admin admin) {
		Session session = getSession();
		session.persist(admin);
	}
	
	@Transactional(readOnly = true)
	public Admin validateAdmin(String adminEmail, String adminPassword) {
		
		String query = "FROM Admin WHERE adminEmail = :email AND adminPassword = :password";

		try {
			Query<Admin> adminDetails = sessionFactory.getCurrentSession().createQuery(query, Admin.class);
			
			adminDetails.setParameter("email", adminEmail);
			adminDetails.setParameter("password", adminPassword);
			
			return adminDetails.uniqueResult();
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
}
