package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.model.Account;
import com.model.Customer;
import com.model.Transaction;
import com.utils.AccountUtils;

@Component
public class AccountDao {

	@Autowired
	SessionFactory sessionFactory;

	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}

	@Transactional
	public Account createCustomerAndAccount(Customer customer) {
		Session session = getSession();
		session.persist(customer);

		String accountNumber = AccountUtils.generateAccountNumber();
		String tempPassword = AccountUtils.generateTempPassword();

		Account account = new Account();
		account.setAccountNumber(accountNumber);
		account.setAccountPassword(tempPassword);
		account.setAccountBalance(0.00);
		account.setCustomer(customer);
		account.setFirstLogin(true);

		session.persist(account);

		return account;
	}

	@Transactional(readOnly = true)
	public Account validateCustomerAccount(String accountNumber, String accountPassword) {
		String hqlquery = "from Account WHERE accountNumber = :account_number AND accountPassword = :account_password";

		try {
			Query<Account> query = sessionFactory.getCurrentSession().createQuery(hqlquery, Account.class);

			query.setParameter("account_number", accountNumber);
			query.setParameter("account_password", accountPassword);

			return query.uniqueResult();

		} catch (Exception e) {
			e.getStackTrace();
			return null;
		}
	}

	@Transactional(readOnly = true)
	public Account getAccountdetails(String accountNumber) {
		String hqlquery = "from Account where accountNumber = :account_number ";

		try {
			Query<Account> query = sessionFactory.getCurrentSession().createQuery(hqlquery, Account.class);

			query.setParameter("account_number", accountNumber);

			return query.uniqueResult();

		} catch (Exception e) {
			e.getStackTrace();
			return null;
		}
	}

	@Transactional
	public void addAmount(String accountNumber, double amountToAdd) {
		Session session = sessionFactory.getCurrentSession();

		Account account = session.get(Account.class, accountNumber);

		if (account != null) {
			double addedAmount = account.getAccountBalance() + amountToAdd;
			account.setAccountBalance(addedAmount);
			session.merge(account);
			System.out.println("Balance updated to: " + addedAmount);

		} else {
			System.out.println("no Account found");
		}

	}

	@Transactional
	public boolean TransferedAmount(String fromAccountNumber, String toAccountNumber, double amount) {
		Session session = sessionFactory.getCurrentSession();

		Account sourceAccount = session.get(Account.class, fromAccountNumber);
		Account destAccount = session.get(Account.class, toAccountNumber);

		if (sourceAccount != null && destAccount != null && sourceAccount.getAccountBalance() >= amount) {
			sourceAccount.setAccountBalance(sourceAccount.getAccountBalance() - amount);
			destAccount.setAccountBalance(destAccount.getAccountBalance() + amount);

			session.merge(sourceAccount);
			session.merge(destAccount);

			Transaction transaction = new Transaction();
			transaction.setFromAccountNumber(fromAccountNumber);
			transaction.setToAccountNumber(toAccountNumber);
			transaction.setAmount(amount);

			session.persist(transaction);

			return true;
		} else {
			System.out.println("No sufficient Balance");
		}
		return false;
	}

	@Transactional(readOnly = true)
	public List<Account> getAllAccountsWithCustomers() {
		Session session = sessionFactory.getCurrentSession();
		String hql = "FROM Account a LEFT JOIN FETCH a.customer";
		return session.createQuery(hql, Account.class).getResultList();
	}

	@Transactional(readOnly = true)
	public List<Account> getAllAccountsWithCustomersAndLoans() {
		Session session = sessionFactory.getCurrentSession();

		String hql = "SELECT DISTINCT a FROM Account a " + "LEFT JOIN FETCH a.customer " + "LEFT JOIN FETCH a.loans";

		return session.createQuery(hql, Account.class).getResultList();
	}

	@Transactional
	public void updateCustomerDetails(String accountId, String customerName, String customerEmail) {
		Session session = getSession();
		Account account = session.get(Account.class, accountId);
		if (account != null) {
			Customer customer = account.getCustomer();
			if (customer != null) {
				customer.setCustomerName(customerName);
				customer.setCustomerEmail(customerEmail);
				session.merge(customer);
			}
		}
	}

	@Transactional(readOnly = true)
	public Account findByAccountNumber(String accountNumber) {
		try {
			String hql = "FROM Account WHERE accountNumber = :accountNumber";
			Query<Account> query = getSession().createQuery(hql, Account.class);
			query.setParameter("accountNumber", accountNumber);
			return query.uniqueResult();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Transactional
	public void update(Account account) {
		Session session = getSession();
		try {
			session.merge(account);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
