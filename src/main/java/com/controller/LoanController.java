package com.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.dao.LoanDao;
import com.model.Loan;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/loan")
public class LoanController {

	@Autowired
	private LoanDao loanDao;

	@RequestMapping("/loanrequest")
	public String loanRequest() {
		return "loanrequest";
	}

	@PostMapping("/loanrequested")
	public String loanRequested(@RequestParam("loanTitle") String loanTitle,
								@RequestParam("loanAmount") double loanAmount, 
								HttpSession session) {
		
		String accountNumber = (String) session.getAttribute("accountNumber");
		
		if (accountNumber == null) {
			return "bankcustomerlogin";
		}
		loanDao.createLoanRequest(loanTitle, loanAmount, accountNumber);
		return "bankcustomerdashboard";
	}

	@GetMapping("/manageloans")
	public String manageAllLoans(Model model) {
		List<Loan> loans = loanDao.getAllLoans();
		model.addAttribute("loanList", loans);
		return "manageloans";
	}

	@PostMapping("/updateloanstatus")
	public String updateLoanStatus(@RequestParam("loanId") int loanId, 
								   @RequestParam("status") String status) {
		
		loanDao.updateLoanStatus(loanId, status);
		return "bankadmindashboard";
	}

	@GetMapping("/viewloan")
	public String showUerLoans(HttpSession session, Model model) {
		
		String accountNumber = (String) session.getAttribute("accountNumber");
		
		if (accountNumber == null) {
			return "bankcustomerlogin";
		}
		List<Loan> loans = loanDao.getLoansByAccountNumber(accountNumber);
		model.addAttribute("loans", loans);
		return "viewloans";
	}
}