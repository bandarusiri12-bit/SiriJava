package com.logicalStatements;

import java.util.Scanner;

public class LS_MovieTicket {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Movie Types***********");
		String movie ="";
		
	

		do {
			
			System.out.println("1 -> Regular");
			System.out.println("2 -> Premium");
			System.out.println("3 -> Recliner");
			int movieType = sc.nextInt();
			
			switch(movieType) {
			
			case 1 ->	{
				System.out.println("Enter num of tickets");
				int tickets = sc.nextInt();

				
				System.out.println("Regular:"+ tickets*150);
			}

			case 2 ->{
				
				System.out.println("Enter num of tickets");
				int tickets = sc.nextInt();

				System.out.println("Premium:"+tickets* 250);
			}
			
			case 3 ->	{
				
				System.out.println("Enter num of tickets");
				int tickets = sc.nextInt();

				
				System.out.println("Recliner:"+ tickets*400);
			}

			default -> System.out.println("Invalid");
			
			}
			System.out.println("Do you want to continue? click y for yes and n for NO");
			movie =sc.next();
			
		}while(movie.equalsIgnoreCase("y"));
		System.out.println("Exit");


		sc.close();

	}
	

}
