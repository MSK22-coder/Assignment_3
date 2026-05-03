package com.learn.Assignment_3;

public class BankAccount {
	
	private String accountNumber;
	private String accountHolderName;
	private double balance;
	private  String accountType;
	

	public BankAccount(String accountNumber, String accountHolderName, double balance, String accountType) {
		//super();
		this.accountNumber = accountNumber;
		if(accountHolderName !="" && accountHolderName != null) {
			this.accountHolderName = accountHolderName;
		}
		else {
			this.accountHolderName="unknown";
			System.out.println("Enter valid name!! Setting name to Unknown");
		}
		if(balance>=1000) {
			this.balance = balance;
		}
		else {
			this.balance=1000;
			System.out.println("Minimun balance is 1000! Setting to it");
		}
		if("Savings".equals(accountType) || "Current".equals(accountType)) {
			this.accountType = accountType;
		}
		else {
			this.accountType="Savings";
			System.out.println("Account type invalid! Only Savings or Current!! Setting to Savings");
		
		}
	}

	public String getAccountHolderName() {
		
		return accountHolderName;
	}

	public void setAccountHolderName(String accountHolderName) {
		if(accountHolderName !="" && accountHolderName != null) {
			this.accountHolderName = accountHolderName;
		}
		else {
			System.out.println("Enter valid name");
		}
	}

	public String getAccountType() {
		
		return accountType;
	}

	public void setAccountType(String accountType) {
		if(accountType == "Savings" || accountType == "Current") {
			this.accountType = accountType;
		}
		else {
			
			System.out.println("Account type invalid! Only Savings or Current");
		}
		
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}
	
	
	public boolean deposit(double amount) {
		if(amount > 0 && amount <= 50000) {
			balance=balance+amount;
			System.out.println("Depositing ₹"+amount+"...");
			System.out.println("Deposit successful! New Balance: "+balance);
			return true;
		}
		else {
			System.out.println("Attempting to deposit ₹"+amount+"...");
			System.out.println("Deposit failed! Maximum deposit per transaction is ₹50,000.");
			return false;
		}
	}
	
	public boolean withdraw(double amount) {
		if(amount>0 && (balance-amount) > 1000) {
			balance -= amount;
			System.out.println("Withdrawing ₹"+amount+"...");
			System.out.println("Withdraw successful! New Balance: ₹"+balance);
			return true;
		}
		else {
			System.out.println("Attempting to withdraw ₹"+amount+"...");
			System.out.println("Insufficient balance! Minimum ₹1000 must be maintained.");
			return false;
		}
	}
	
	public void displayAccountInfo() {
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Holder Name: "+accountHolderName);
		System.out.println("Initial Balance: ₹"+balance);
		System.out.println("Account Type: "+accountType);
		
	}

}
