package com.methods;
import java.util.Scanner;

public class BankAccount {
	// with return type +no parameters
	double balance=10000;
	
	Scanner sc=new Scanner(System.in);

	  void main(String[] args) {
		System.out.println("main method started");
		
		double amount=DepositAmount();

		double wamount=withdrawAmount();
		
		double finalbalance=balance+amount-wamount;
		System.out.println("Final balance is:"+finalbalance);

	}

	double DepositAmount() {
		double amount;
		System.out.println("enter deposit amount");
		amount=sc.nextDouble();
		return amount;

		
	}
	
	double withdrawAmount() {
		double wamount;
		System.out.println("enter withdraw amount");
		wamount=sc.nextDouble();
		return wamount;

	}
	

}
