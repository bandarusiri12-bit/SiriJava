package com.methods;
import java.util.Scanner;

public class Atm {
	double balance=10000.00;

	  void main(String[] args) {
		 
		 System.out.println("main method started");
		 Scanner sc =new Scanner(System.in);
		 
		 System.out.println("Enter how much you want to deposit");
		 double amount=sc.nextDouble();
		 Deposit(amount);
  
		 
		 System.out.println("Enter how much you want to Withdraw");
		 double wamount =sc.nextDouble();
		 Withdraw(wamount);
		 
		
		 CheckBalance();
	}

	 
	 void Deposit(double amount) {
		 
		 if (amount>0) {
			 
			 balance= balance + amount;
			 
		 }
		 
		 else {
			 System.err.println("entered invalid amount");
		 }
		 
	 }
	 
	 void Withdraw(double amount) {
		 if(balance>amount) {
		 
		 
		 balance=balance-amount;
		 
	 }
		 
		 else {
			 
			 System.err.println("entered invalid withdrwa amount your balance is insufficient");

		 }
}
	 
	 void CheckBalance() {
		 System.out.println("the current balance:"+balance);
	 }
}


