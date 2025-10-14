package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.model.Account;
import com.model.Loan;

import jakarta.transaction.Transactional;

@Component
@Transactional
public class LoanDao {

	@Autowired
	SessionFactory sessionFactory;

	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}

	public void createLoanRequest(String loanTitle, double loanAmount, String accountNumber) {
		Session session = sessionFactory.getCurrentSession();
		Account account = session.get(Account.class, accountNumber);

		if (account != null) {
			Loan loan = new Loan();
			loan.setLoanTitle(loanTitle);
			loan.setLoanAmount(loanAmount);
			loan.setLoanStatus("Requested");

			loan.setAccount(account);

			session.persist(loan);
		}
	}

	public List<Loan> getAllLoans() {
		Session session = sessionFactory.getCurrentSession();
		String hql = "FROM Loan l LEFT JOIN FETCH l.account a LEFT JOIN FETCH a.customer";
		return session.createQuery(hql, Loan.class).getResultList();
	}

	public void updateLoanStatus(int loanId, String status) {
		Session session = sessionFactory.getCurrentSession();
		Loan loan = session.get(Loan.class, loanId);
		if (loan != null) {
			loan.setLoanStatus(status);
			session.merge(loan);
		}
	}

	public List<Loan> getLoansByAccountNumber(String accountNumber) {
		Session session = sessionFactory.getCurrentSession();
		String hql = "FROM Loan l WHERE l.account.accountNumber = :accountNumber";
		return session.createQuery(hql, Loan.class).setParameter("accountNumber", accountNumber).getResultList();
	}

}
