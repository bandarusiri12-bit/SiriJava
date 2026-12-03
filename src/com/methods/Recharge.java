package com.methods;
import java.util.Scanner;

public class Recharge {
	double balance=500;
	
	 void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your recharge amount");
		double amount=sc.nextDouble();
		RechargeAmount( amount);
		
		System.out.println("Enter your deduct amount");
		double damount=sc.nextDouble();
		 DeductReacharge( damount);
		 CheckBalance();
	}

	void RechargeAmount(double amount) {
	 balance=balance+amount;
		System.out.println("Recharge amount is"+balance);

		
	}
	
	void DeductReacharge(double damount) {
		
		balance=balance-damount;
		System.out.println("Deduct Recharge amount is"+balance);
	}
	void CheckBalance() {
		System.out.println("check balance is"+balance);

	}
}
