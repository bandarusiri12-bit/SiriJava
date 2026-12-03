package com.methods;
import java.util.Scanner;

public class Student {
	//enter marks
	//calculate total
	//average
	//result
	double average;
	int marks;
	int sub1;
	int sub2;
	int sub3;

	 void main(String[] args) {
		System.out.println("main method started");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks");
		int sub1=sc.nextInt();
		int sub2=sc.nextInt();
		int sub3=sc.nextInt();
		Total(sub1,sub2,sub3);
		 Average();

		

	}
	
	void Total(int sub1, int sub2,int sub3) {
		marks=sub1+sub2+sub3;
		System.out.println("total marks is "+ marks);
		
	}
	
	void Average() {
		average=marks / 3.0;
		System.out.println("Average of 3 subjects is "+average);
	}

}
