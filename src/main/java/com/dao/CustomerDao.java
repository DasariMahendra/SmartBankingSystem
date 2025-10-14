package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.model.Customer;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class CustomerDao {

	@Autowired
	SessionFactory sessionFactory;

	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}

	public void saveCustomer(Customer customer) {
		Session session = getSession();
		session.persist(customer);
	}

	public Customer validateCustomer(String accountNumber, String accountPassword) {
		String hqlquery = "FROM Customer WHERE accountNumber = :accNum AND accountPassword = :tempPass";

		try {
			Query<Customer> query = sessionFactory.getCurrentSession().createQuery(hqlquery, Customer.class);

			query.setParameter("accNum", accountNumber);
			query.setParameter("tempPass", accountPassword);

			return query.uniqueResult();

		} catch (Exception e) {
			e.getStackTrace();
			return null;
		}
	}

}
