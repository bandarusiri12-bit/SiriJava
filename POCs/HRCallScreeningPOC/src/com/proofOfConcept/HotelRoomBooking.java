package com.proofOfConcept;

import java.util.Scanner;

public class HotelRoomBooking {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		double TotalBill=0;
		System.out.println("============Hotel Room Booking=========");

		String yn ="";
		
		
		do {
			System.out.println("Single Room -> 1");
			System.out.println("Double Room -> 2");
			System.out.println("Deluxe Room -> 3");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			System.out.println("Number of days");
			int days = sc.nextInt();
			
			
			switch(choice) {
			
			
			

			case 1 ->{
				
				System.out.println("Enter your single room category");
				System.out.println("AC -> AC ROOM");
				System.out.println("NON -AC -> NON AC ROOM");
				String category =sc.next();
				
				
				switch(category) {
				
				case "AC" -> {
					
					double srAcPrice = 2000;
					
					double roomTotal =srAcPrice*days;
					TotalBill = TotalBill+roomTotal;
					System.out.println("-----------------");

					System.out.println("Single AC Room Price :"+srAcPrice);

					System.out.println("Single AC Room :"+roomTotal);
					
				}
				
				
				case "NON-AC" -> {
					
                    double srNAcPrice = 1550;
					
					double roomTotal =srNAcPrice*days;
					TotalBill = TotalBill+roomTotal;
					System.out.println("-----------------");

					System.out.println("Single NON AC Room Price :"+srNAcPrice);

					System.out.println("Single NON AC Room :"+roomTotal);
					
					
				}
				
				
				
				
				}

				
				
				
			}
			
			
			case 2 -> {
				
				
				
				System.out.println("Enter your Double room category");
				System.out.println("AC -> AC ROOM");
				System.out.println("NON -AC -> NON AC ROOM");
				String category =sc.next();
				
				
				switch(category) {
				
				
				case "AC" -> {
					
					
					double drAcPrice = 3000;
					
					double roomTotal =drAcPrice*days;
					TotalBill = TotalBill+roomTotal;
					
					System.out.println("-----------------");

					System.out.println("Double AC Room Price:"+drAcPrice);

					System.out.println("Double AC Room :"+roomTotal);
					
					
				}
				
				
				case "NON-AC" ->{
					
                     double drNAcPrice = 2500;
					
					double roomTotal =drNAcPrice*days;
					TotalBill = TotalBill+roomTotal;
					
					System.out.println("-----------------");

					System.out.println("Double NON AC Room Price:"+drNAcPrice);

					System.out.println("Double NON  AC Room :"+roomTotal);
					
					
				}
				
				}
				
				
				
			}
			
			
			case 3 -> {
				
				
				System.out.println("Enter your Deluxee room category");
				System.out.println("AC -> AC ROOM");
				System.out.println("NON -AC -> NON AC ROOM");
				String category =sc.next();
				
				
				
				switch(category) {
				
				case "AC" ->{
					
					
					double dxAcPrice =5000;
					double roomTotal = dxAcPrice*days;
					TotalBill = TotalBill+roomTotal;
					
					System.out.println("-----------------");


					System.out.println("Deluxe AC Room Price :"+dxAcPrice);

					System.out.println("Deluxe AC Room price:"+roomTotal);

					
				}
				
				case "NON-AC" ->{
					
					
					
					double dxNAcPrice =4000;
					double roomTotal = dxNAcPrice*days;
					TotalBill = TotalBill+roomTotal;
					
					System.out.println("-----------------");


					System.out.println("Deluxe NON AC Room Price :"+dxNAcPrice);

					System.out.println("Deluxe NON AC  Room total price:"+roomTotal);


					
				}
				
			
				
				
				}
				
				
				
				
				
			}
			
			default -> System.out.println("Invalid Room");

			}
		System.out.println("Do you want to continue with another Room click y for yes and n for no");
		yn = sc.next();
	

		
		} while(yn.equalsIgnoreCase("y"));
		
		System.out.println("----------------------");

		System.out.println("TotalBill:"+TotalBill);
		System.out.println("----------------------");

		
		System.out.println("Thank You Visit Again !!");


sc.close();
	}

}
