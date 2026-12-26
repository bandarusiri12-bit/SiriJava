package com.logicalStatements;
import java.util.Scanner;

public class Driving {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a color to know Driving Instruction");
		
		String color =sc.next().toUpperCase();
		
	String drivingInfo=	switch(color) {
	case "RED" -> "STOP";
	case "YELLOW" -> "GET READY";
	case "GREEN" -> "GO";
	default -> "INVALID";
	
	
	};
		
	System.out.println(drivingInfo);
	sc.close();
		

	}

	
}
