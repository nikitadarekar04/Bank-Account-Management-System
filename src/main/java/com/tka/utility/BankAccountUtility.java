package com.tka.utility;

import java.util.Scanner;

import com.tka.entity.BankAccount;

public class BankAccountUtility {
	Scanner scanner = new Scanner(System.in);

	public  BankAccount takeAccountDetail() {
        System.out.println("Enter Account no:");
		String accountNumber = scanner.nextLine();
		
		System.out.println("Enter Account Holder Name:");
		String accountHolderName = scanner.nextLine();
		
		System.out.println("Enter Account Balance:");
		double accountBalance = scanner.nextDouble();
		
		System.out.println("Enter Account Type:");
		String accountType = scanner.nextLine();
		
		System.out.println("Enter Create At:");
		String createdAt = scanner.nextLine();
		
		System.out.println("Enter Branch:");
		String branch = scanner.nextLine();
		
		System.out.println("Enter IFSC Code:");
		String ifscCode = scanner.nextLine();

		BankAccount bankAccount = new BankAccount(accountNumber, accountHolderName, accountBalance, accountType,
				createdAt, branch, ifscCode);

		return bankAccount;

	}

}
