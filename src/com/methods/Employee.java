package com.methods;
import java.util.Scanner;

public class Employee {
	
	Scanner sc=new Scanner(System.in);

	//with return type +No parameters

	  void main(String[] args) {
		
		System.out.println("main method started");
	

		double hra =houseRentAllowance();
		double bsal=basicSalary();
		double totalsalary=hra+bsal;
		System.out.println("totalsalary is :"+totalsalary);
		display( hra); 
	
	}
	
	double houseRentAllowance(){
		double hra;
		System.out.println("Enter your house rent allowance is:");
		hra =sc.nextDouble();
		return hra;

		
		
	}
	
	double basicSalary() {
		double bsal;
		System.out.println("Enter your basic salary:");
		bsal=sc.nextDouble();
		return bsal;
		

		
	}
 void display(double hra) {
		System.out.println(hra);
	}
	

}
