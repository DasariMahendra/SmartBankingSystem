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

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/customeraccount")
public class AccountController {

	@Autowired
	private AccountDao accountDao;

	@PostMapping("/customerlogin")
	public String customerAccountLogin(@RequestParam("accountNumber") String accountNumber,
									   @RequestParam("accountPassword") String accountPassword, 
									   HttpSession httpSession) {

		Account account = accountDao.validateCustomerAccount(accountNumber, accountPassword);

		if (account != null) {
			httpSession.setAttribute("accountNumber", accountNumber);
			if (account.isFirstLogin()) {
				return "createpassword";
			}
			return "bankcustomerdashboard";
		} else {
			return "bankcustomerlogin";
		}
	}

	@GetMapping("/viewbankaccount")
	public String viewAccount(Model model, HttpSession httpSession) {
		
		String accountNumber = (String) httpSession.getAttribute("accountNumber");
		
		Account account = accountDao.getAccountdetails(accountNumber);
		if (account != null) {
			model.addAttribute("account", account);
		}
		return "viewcustomerbankaccount";
	}

	@GetMapping("/addamount")
	public String addAmount() {
		return "addamount";
	}

	@PostMapping("/addedamount")
	public String addedAmount(@RequestParam("amountToAdd") double amountToAdd, 
							  HttpSession httpSession) {
		
		String accountNumber = (String) httpSession.getAttribute("accountNumber");
		
		if (accountNumber != null) {
			accountDao.addAmount(accountNumber, amountToAdd);
		}
		return "bankcustomerdashboard";
	}

	@GetMapping("/transferamount")
	public String transferAmount() {
		return "transferamount";
	}

	@PostMapping("/transferedamount")
	public String transferedAmount(@RequestParam("fromAccountNumber") String fromAccountNumber,
								   @RequestParam("toAccountNumber") String toAccountNumber, 
								   @RequestParam("amount") double amount,
								   HttpSession session, Model model) {
		
		String sessionAccountNumber = (String) session.getAttribute("accountNumber");
		
		if (sessionAccountNumber == null || !sessionAccountNumber.equals(fromAccountNumber)) {
			return "bankcustomerlogin";
		}
		boolean success = accountDao.TransferedAmount(fromAccountNumber, toAccountNumber, amount);

		if (success) {
			System.out.println("Amount transferred successfully!");
			return "bankcustomerdashboard";
		} else {
			System.out.println("Insufficient balance or account not found!");
			return "bankcustomerdashboard";
		}
	}
}