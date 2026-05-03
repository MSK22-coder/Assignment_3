package com.learn.Assignment_3;

import java.util.Scanner;

public class Customer {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter details:");
		System.out.println();
		System.err.println("Enter account number:");
		String accountNumber=sc.nextLine();
		System.out.println("Enter Account holder name:");
		String accountHolderName=sc.nextLine();
		System.out.println("Enter balance:");
		double balance=sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter type:");
		String accountType=sc.nextLine();
		//System.out.printf("%s%s%f%s",accountNumber,accountHolderName,balance,accountType);
		
		BankAccount b=new BankAccount(accountNumber,accountHolderName,balance,accountType);
		//b.displayAccountInfo();// TODO Auto-generated method stub
		b.deposit(balance);
		b.displayAccountInfo();
		
		b.withdraw(balance);
		b.displayAccountInfo();

	}

}
