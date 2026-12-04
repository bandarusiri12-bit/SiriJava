package com.methods;
import java.util.Scanner;
public class Wallet {
// add money
	//spend money
	//check balance
	
	double balance=2000;
	double amount;
	double spendamount;
	double finalbalance;
	 void main(String[] args) {
		System.out.println("main method started");
		Scanner sc =new Scanner(System.in);
		
		System.out.println("Enter add money");
		double amount=sc.nextDouble();
		addMoney( amount);
		
		System.out.println("Enter spend money");

		double spendamount=sc.nextDouble();
		spendMoney( spendamount);
		checkBalance();

	}

	void addMoney(double amount) {
		balance=balance+amount;
		System.out.println("added money is:"+amount);

	
	}
	
	void spendMoney(double spendamount) {
		balance=balance-spendamount;
		System.out.println("Spend money is:"+spendamount);

		
	}
	
	void checkBalance() {
		
		System.out.println("Check balance:"+balance);

	}
}



