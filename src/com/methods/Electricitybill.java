package com.methods;
import java.util.Scanner;

public class Electricitybill {

	Scanner sc =new Scanner(System.in);
	// with return type no parameters
 void main(String[] args) {
		System.out.println("main method started");
		int u1=getUnits();
		double r1=getRate();
		double finalbill=u1*r1;
		System.out.println("final bill is:"+finalbill);


	}

	int getUnits() {
		int u;
		System.out.println("enter units");
	   int u1=sc.nextInt();
		return u1;

	}
	
	double getRate() {
		double r;
		System.out.println("enter rate");
		double r1=sc.nextDouble();
		return r1;
	}
}
