package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.AccountDao;
import com.model.Account;
import com.model.Customer;

@Service
public class AccountService {

	@Autowired
	private AccountDao accountDao;

	@Autowired
	private JavaMailSender javaMailSender;

	@Transactional
	public void createCustomerAccount(Customer customer) {
		Account account = accountDao.createCustomerAndAccount(customer);

		sendEmail(customer.getCustomerEmail(), account.getAccountNumber(), account.getAccountPassword());

	}

	private String sendEmail(String customerEmail, String accountNumber, String accountPassword) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(customerEmail);
		mailMessage.setSubject("Your Bank Account Created");
		mailMessage.setText("Welcome! Your account has been created.\n" + "Account Number: " + accountNumber + "\n"
				+ "Temporary Password: " + accountPassword);

		javaMailSender.send(mailMessage);
		return "Mail Sent";

	}

}
