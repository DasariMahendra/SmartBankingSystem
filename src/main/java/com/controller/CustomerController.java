package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.dao.AccountDao;
import com.model.Account;
import com.model.Customer;

@Controller
@RequestMapping("/customer")
public class CustomerController {

	@Autowired
	private AccountDao accountDao;

	@GetMapping("/login")
	public String showCustomerLoginPage() {
		return "bankcustomerlogin";
	}

	@PostMapping("/create")
	public String createNewCustomerAndAccount(@RequestParam("name") String customerName,
									  		  @RequestParam("email") String customerEmail,
											  @RequestParam("phone") String customerPhoneNumber) {

		Customer customer = new Customer();
		customer.setCustomerName(customerName);
		customer.setCustomerEmail(customerEmail);
		customer.setCustomerPhoneNumber(customerPhoneNumber);

		accountDao.createCustomerAndAccount(customer);

		return "bankadmindashboard";
	}

	@PostMapping("/resetPassword")
	public String resetPassword(@RequestParam("accountNumber") String accountNumber,
								@RequestParam("newPassword") String newPassword,
								Model model) {

		Account account = accountDao.findByAccountNumber(accountNumber);

		if (account == null) {
			model.addAttribute("error", "Account not found");
			return "bankcustomerlogin";
		}

		account.setAccountPassword(newPassword);
		account.setFirstLogin(false);
		accountDao.update(account);

		model.addAttribute("message", "Password reset successful! Please login.");
		return "bankcustomerlogin";
	}
}
