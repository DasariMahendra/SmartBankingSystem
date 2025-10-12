package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.dao.AdminDao;
import com.model.Admin;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private AdminDao adminDao;
	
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
	
	@PostMapping("/adminlogin")
	public String adminLogin(@RequestParam("adminEmail") String adminEmail,
							 @RequestParam("adminPassword") String adminPassword, 
							 HttpSession session) {
		
		Admin admin = adminDao.validateAdmin(adminEmail, adminPassword);
		
		if(admin != null) {
			session.setAttribute("LoggedinAdmin", adminEmail);
			return "bankadmindashboard";
		}else {
			return "bankadminlogin";
		}
	}
	
	@GetMapping("/createbankaccount")
	public String createBankAccount() {
		return "addcustomerbankaccount";
	}
	
	@GetMapping("/viewallcustomers")
	public String viewAllCustomers() {
		return "viewallcustomers";
	}
	
	@GetMapping("/manageloans")
	public String manageLoans() {
		return "manageloans";
	}
	
	@GetMapping("/managecustomers")
	public String manageCustomers() {
		return "managecustomers";
	}
}
