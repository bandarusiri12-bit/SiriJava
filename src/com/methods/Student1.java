package com.methods;
import java.util.Scanner;

public class Student1 {

	Scanner sc =new Scanner(System.in);
	 void main(String[] args) {
		
		System.out.println("main method started");
		
		double sub1=getSubject1marks();
		double sub2=getSubject2marks();
		double sub3=getSubject3marks();
		double total=sub1+sub2+sub3;
		System.out.println("total marks is:"+total);
		double average=total/3;
		System.out.println("average marks is:"+average);



	}
	
	double getSubject1marks() {
		double sub1;
		System.out.println("Enter your sub1 marks");
		 sub1=sc.nextDouble();
		return sub1;
	}
	
	double getSubject2marks() {
		double sub2;
		System.out.println("Enter your sub2 marks");
		 sub2=sc.nextDouble();
		return sub2;

	}
	
	double getSubject3marks() {
		double sub3;
		System.out.println("Enter your sub3 marks");
		 sub3=sc.nextDouble();
		return sub3;

	}

}
