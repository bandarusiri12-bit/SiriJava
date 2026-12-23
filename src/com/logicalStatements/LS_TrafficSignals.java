package com.logicalStatements;

import java.util.Scanner;

public class LS_TrafficSignals {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a signal");
		String signal = sc.next().toUpperCase();
		
		switch(signal) {
		case "R" -> System.out.println("Stop");
		case "Y" -> System.out.println("Ready");
		case "G" -> System.out.println("Go");
		default -> System.out.println("Invalid");
		
		}
		
		sc.close();
	}

}
