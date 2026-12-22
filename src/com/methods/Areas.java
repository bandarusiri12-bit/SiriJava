package com.methods;
import java.util.Scanner;

public class Areas {

	// WAP to print the AReas of below.
	//Area of Triangle : 0.5 * base * height 
	//Area of Rectangle : Length * breadth 
	//Area of Square : Side & Side 
	//Area of Of Circle : PI * r * r 
	
	Scanner sc =new Scanner(System.in);
	 void main(String[] args) {

		System.out.println("main method started");
		double tbase=traingleBase();
		double theight=traingleHeight();
		double Area= 0.5* tbase*theight;
		System.out.println("Area of Traingle is:"+Area);
	
		double Rectleng=rectangleLength();
		double Rectbreadth=rectangleBreadth();
		double Rectanglearea=Rectleng*Rectbreadth;
		System.out.println("Area of Rectangle is:"+Rectanglearea);
		
		double sqSide=squareSide();
		
		double SquareArea=sqSide*sqSide;
		System.out.println("Area of Square is:"+SquareArea);
		
		double radius1=circleRadius1();
	
		double CircleArea=Math.PI*radius1*radius1;
		System.out.println("Area of circle is:"+CircleArea);




	}
	
	double traingleBase() {
		double tbase;
		System.out.println("Enter base of the traingle");
		tbase=sc.nextDouble();
		return tbase;
		
	}
	
	double traingleHeight() {
		double theight;
		System.out.println("Enter height of the traingle");
		theight=sc.nextDouble();
		return theight;

	}
	
	double rectangleLength() {
		double Rectleng;
		System.out.println("Enter length of the rectangle");
		Rectleng=sc.nextDouble();
		return Rectleng;

		
	}

	double rectangleBreadth() {
		double Rectbreadth;
		System.out.println("Enter breadth of the rectangle");
		Rectbreadth=sc.nextDouble();
		return Rectbreadth;

	}
	
	double squareSide() {
		double sqSide;
		System.out.println("Enter side of the square");
		sqSide=sc.nextDouble();
		return sqSide;

	}
	


	
	
	double circleRadius1() {
		double radius1;
		System.out.println("Enter radius1 of the circle");
		radius1=sc.nextDouble();
		return radius1;

	}
	
	
}
