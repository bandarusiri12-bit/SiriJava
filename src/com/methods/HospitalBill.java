package com.methods;
import java.util.Scanner;
public class HospitalBill {
	// consultation fee
	//medicine fee
	//test fee
	//total bill
	// no return type +parameters
	double Startingbill=0;

	void main(String[] args) {
		System.out.println("main method started");
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Consultation Fee");
		double consFee=sc.nextDouble();
		consultationFee( consFee);

		System.out.println("Enter Medicine Fee");
		double medFee=sc.nextDouble();
		medicineFee( medFee);

		System.out.println("Enter Test Fee");
		double testFee=sc.nextDouble();
		testFee( testFee);
		totalbill();


		
	}
	
	void consultationFee(double consFee) {
		
		Startingbill=Startingbill+consFee;
		System.out.println("Consultation Fees is"+consFee);
		
	}
	
	void medicineFee(double medFee) {
		
		Startingbill=Startingbill+medFee;
		System.out.println("Medicine Fees is"+medFee);

	}
	
	void testFee(double testFee) {
		Startingbill=Startingbill+testFee;
		System.out.println("Test Fees is"+testFee);

	}
	
	void totalbill() {
	
	
		System.out.println("Total bill is"+Startingbill);

		
	}

}
