package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.dao.AccountDao;
import com.dao.AdminDao;
import com.model.Account;
import com.model.Admin;
import com.model.Customer;
import com.service.AccountService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private AdminDao adminDao;

	@Autowired
	private AccountDao accountDao;

	@Autowired
	private AccountService accountService;

	@GetMapping("/login")
	public String showAdminLoginPage() {
		return "bankadminlogin";
	}

	@GetMapping("/signup")
	public String showAdminSignUpPage() {
		return "bankadminsignup";
	}

	@PostMapping("/adminsignup")
	public String adminSignup(Admin admin) {
		adminDao.saveAdmin(admin);
		return "bankadminlogin";
	}

	@PostMapping("/admindashboard")
	public String adminLogin(@RequestParam("adminEmail") String adminEmail,
							 @RequestParam("adminPassword") String adminPassword, 
							 HttpSession session) {

		Admin admin = adminDao.validateAdmin(adminEmail, adminPassword);

		if (admin != null) {
			session.setAttribute("LoggedInAdmin", adminEmail);
			return "bankadmindashboard";
		} else {
			return "bankadminlogin";
		}
	}

	@GetMapping("/createbankaccount")
	public String createBankAccount() {
		return "addcustomerbankaccount";
	}

	@PostMapping("/createdbankaccount")
	public String createdBankAccount(@RequestParam("name") String name, 
									 @RequestParam("age") int age,
									 @RequestParam("email") String email, 
									 @RequestParam("phoneNumber") String phoneNumber, 
									 HttpSession session) {

		if (session.getAttribute("LoggedInAdmin") == null) {
			return "bankadminlogin";
		}

		Customer customer = new Customer();
		customer.setCustomerName(name);
		customer.setCustomerAge(age);
		customer.setCustomerEmail(email);
		customer.setCustomerPhoneNumber(phoneNumber);

		accountService.createCustomerAccount(customer);

		return "bankadmindashboard";
	}

	@GetMapping("/viewallcustomers")
	public String viewAllAccounts(Model model) {
		
		List<Account> accounts = accountDao.getAllAccountsWithCustomers();
		model.addAttribute("accounts", accounts);
		return "viewallcustomers";
	}

	@GetMapping("/managecustomers")
	public String manageCustomers(Model model) {
		
		List<Account> accounts = accountDao.getAllAccountsWithCustomers();
		model.addAttribute("accounts", accounts);
		return "managecustomers";
	}

	@GetMapping("/updateCustomerForm")
	public String showUpdateCustomerForm(@RequestParam("accountId") String accountId, Model model) {
		
		Account account = accountDao.getAccountdetails(accountId);
		
		if (account != null) {
			model.addAttribute("account", account);
			return "updatecustomerdetails";
		}
		return "bankadmindashboard";
	}

	@PostMapping("/updatedcustomerdetails")
	public String updateCustomer(@RequestParam("accountId") String accountId,
							   	 @RequestParam("customerName") String customerName, 
								 @RequestParam("customerEmail") String customerEmail) {
		
		accountDao.updateCustomerDetails(accountId, customerName, customerEmail);
		return "bankadmindashboard";
	}
}
