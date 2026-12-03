package com.methods;
import java.util.Scanner;
public class EmployeeSalary {
	// add basic salary
	//calculate  HRA
	//calculate DA
	//calculate total salary
	
	double basicsalary=20000.00;
	double amount;

  void main(String[] args) {

		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your House Rent Allowance");
		double amount=sc.nextDouble();
		HouseRent(amount);
		
		System.out.println("Enter your Dearness Allowance");
		double damount=sc.nextDouble();
		DearnessAllowance(damount);
		TotalSalary();


	}

	void HouseRent(double amount) {
		basicsalary=basicsalary+amount;
		System.out.println("House Rent Allowance:"+amount);

		
	}
	void DearnessAllowance(double damount) {
		basicsalary=basicsalary+damount;
		System.out.println("Dearness Allowance:"+damount);
		
	}
	
	void TotalSalary() {
		
		System.out.println("Total salary is :"+basicsalary);

	}
}
