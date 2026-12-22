package com.constructors;

public class BankAccount {
	
	long accountNumber;
	String holderName;
	double balance;
	
	// no arg constructor
	
	BankAccount(){
		
		System.out.println("no arg constructor called");
	}
	
	// parameterized constructor with two parameters
	
	BankAccount(long accountNumber,String holderName){
		this.accountNumber=accountNumber;
		this.holderName=holderName;
	}
	
	// parameterized constructor with three parameters
	BankAccount(long accountNumber,String holderName,double balance){
		
		this.accountNumber=accountNumber;
		this.holderName=holderName;
		this.balance=balance;
	}
	

	 void main(String[] args) {
		System.out.println("main method started");
		
		BankAccount b1=new BankAccount();
		b1.accountNumber=987654399;
		b1.holderName="siri";
		b1.balance=987;
		b1.display();
		
		BankAccount b2=new BankAccount(45678,"suma");
		b2.display();
		
		BankAccount b3=new BankAccount(9876,"percy",9000);
		b3.display();

	}
	 
	 void display() {
		 
			System.out.println("account number is"+ accountNumber);
			System.out.println("holderName is"+ holderName);
			System.out.println("balance is"+ balance);
			System.out.println("........................");



	 }

}
