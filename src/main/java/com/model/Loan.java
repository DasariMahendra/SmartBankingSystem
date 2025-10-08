package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "loans")
public class Loan {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int loanId;
	
	private String loanTitle;
	
	private double loanAmount;
	
	private String loanStatus;
	
	@ManyToOne
	@JoinColumn(name = "accountNumber")
	private Account account;
	
	public Loan() {
		
	}

	public Loan(int loanId, String loanTitle, double loanAmount, String loanStatus, Account account) {
		super();
		this.loanId = loanId;
		this.loanTitle = loanTitle;
		this.loanAmount = loanAmount;
		this.loanStatus = loanStatus;
		this.account = account;
	}

	public Loan(String loanTitle, double loanAmount, String loanStatus, Account account) {
		super();
		this.loanTitle = loanTitle;
		this.loanAmount = loanAmount;
		this.loanStatus = loanStatus;
		this.account = account;
	}

	public int getLoanId() {
		return loanId;
	}

	public void setLoanId(int loanId) {
		this.loanId = loanId;
	}

	public String getLoanTitle() {
		return loanTitle;
	}

	public void setLoanTitle(String loanTitle) {
		this.loanTitle = loanTitle;
	}

	public double getLoanAmount() {
		return loanAmount;
	}

	public void setLoanAmount(double loanAmount) {
		this.loanAmount = loanAmount;
	}

	public String getLoanStatus() {
		return loanStatus;
	}

	public void setLoanStatus(String loanStatus) {
		this.loanStatus = loanStatus;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	@Override
	public String toString() {
		return "Loan [loanId=" + loanId + ", loanTitle=" + loanTitle + ", loanAmount=" + loanAmount + ", loanStatus="
				+ loanStatus + ", account=" + account + "]";
	}

}
