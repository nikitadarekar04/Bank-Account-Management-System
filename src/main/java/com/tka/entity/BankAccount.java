package com.tka.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class BankAccount {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
    @Column(unique=true,nullable=false)
	private String accountNumber;
    @Column(nullable=false)
	private String accountHolderName;
	private double balance;
    @Column(nullable=false)
	private String accountType;
    @Column(nullable=false)
	private String createAt;
    @Column(nullable=false)
	private String branch;
    @Column(nullable=false)
	private String ifscCode;
	
	public BankAccount() {
		super();
	}

	public BankAccount(String accountNumber, String accountHolderName, double balance, String accountType,
			String createAt, String branch, String ifscCode) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.accountType = accountType;
		this.createAt = createAt;
		this.branch = branch;
		this.ifscCode = ifscCode;
	}

	public BankAccount(int id, String accountNumber, String accountHolderName, double balance, String accountType,
			String createAt, String branch, String ifscCode) {
		super();
		this.id = id;
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.accountType = accountType;
		this.createAt = createAt;
		this.branch = branch;
		this.ifscCode = ifscCode;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolderName() {
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		this.accountHolderName = accountHolderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getCreateAt() {
		return createAt;
	}

	public void setCreateAt(String createAt) {
		this.createAt = createAt;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}
	

	 public void display() {
		 System.out.println("==============================================================================");
		 System.out.println("id="+id+"\nAccountNumber="+accountNumber+
				 "\nAccountHoulderName="+accountHolderName+"\nBalance="+balance+
				 "\nAccountType="+accountType+"\nCreateAt="+createAt+"\nBranch="+branch+"\nifscCode="+ifscCode);
		 System.out.println("==============================================================================");
	 }
}
