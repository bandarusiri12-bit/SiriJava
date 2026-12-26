package com.logicalStatements;

import java.util.Scanner;

public class AcademicYear {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Academic Year");
		
		int year = sc.nextInt();
		
		
		switch(year) {
		
		case 1 ->{
			
			
			System.out.println("Enter a branch");
			String branch = sc.next().toUpperCase();
			
			
			switch(branch) {
			
			case "CSE" -> {
				
				System.out.println("ENGENNERING MATHEMATICS");
				System.out.println(" ENGENERING PHYSICS");
				System.out.println("ENGENEERING CHEMISTRY");
				System.out.println("GRAPHICS");
				System.out.println("PHYSICS LAB");
				System.out.println("PROGRAMMING LAB");
		
				
				
			}
			
			
			case "ECE" -> {
				
				
				System.out.println("BASIC ELECTRICAL ENG");
				System.out.println("ENGENEERING MECHANICS");
				System.out.println("BASIC ELECTRONICS");
				System.out.println("PROGRAMMING LAB");
				System.out.println("Electromagnetic Theory");
				System.out.println("Control Systems");
		
			}
			
			
			default -> System.out.println("INVALID BRANCH");
			
			
			
			}
		}
		
		
		
		
		case 2 ->{
	
		
		
		System.out.println("Enter a branch");
		String abranch = sc.next().toUpperCase();
		
		
		
		switch(abranch) {
		
		
		case "CSE" -> {
			
			System.out.println("DSA");
			System.out.println("C ");
			System.out.println("OOPS");
			System.out.println("DBMS");
			System.out.println("OS");
			System.out.println("CN");

		
		}
		
		case "ECE" ->{
			
			System.out.println("Digital Electronics");
			System.out.println("Network Theory");
			System.out.println("Signals&Systems");
			System.out.println("Communication Systems");
			System.out.println("Electromagnetic Theory");
			System.out.println("Control Systems");
	
		}
		
		
	
		default -> System.out.println("Invalid");
	
		
		
	

	}		
		}
		default -> System.out.println("INVALID ACADEMIC YEAR");
		
		}
		 sc.close();
		}
	
		




		
	}
	