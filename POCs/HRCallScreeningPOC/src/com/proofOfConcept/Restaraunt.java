package com.proofOfConcept;

import java.util.Scanner;

public class Restaraunt {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("========RED BUCKET BIRYANI &MANDI===========");
		String categoryn="";
	
		double totalbill =0;
		String orderDetails = "";
	


		do {
			

			System.out.println("Enter a category");
			System.out.println("veg -> VEG MENU");
		
			

			System.out.println("nonveg -> NON-VEG MENU");
			System.out.println("cd -> CoolDrinks");
			System.out.println("ds -> Desserts");


			String category = sc.next();

			
	

		switch(category) {
		
		case "veg" ->{
		
			System.out.println(" pb -> Paneer Biryani");
			System.out.println(" cb -> Cashew Biryani");
			
			String vyn = "";
			
		


			double vegTotalBill =0;

		


			do {
				

				System.out.println("Enter a veg item");
				String vegitem =sc.next();
				
				System.out.println("Enter a quantity");
				int quantity =sc.nextInt();


			
			switch(vegitem) {
			

			case "pb" -> {
		
				double pbPrice = 400;
				
				 double itemTotal = pbPrice * quantity;
				 vegTotalBill = vegTotalBill + itemTotal;
				 orderDetails = orderDetails +
			            "Paneer Biryani Price:₹700   Qty: " + quantity +
			             "   Total: ₹" + itemTotal + "\n";

				System.out.println("Paneer Biryani"+itemTotal);

			}
			
			case "cb" ->{
				double cbPrice = 500;
				double itemTotal = cbPrice*quantity;
				 vegTotalBill = vegTotalBill + itemTotal;
				 
				 orderDetails = orderDetails +
				            "Cashew Biryani   Qty: " + quantity +
				            "   Total: ₹" + itemTotal + "\n";
				System.out.println("Cashew Biryani"+itemTotal);

				
			}
				
			default -> System.out.println("Enter item is not available");
				
			}System.out.println("Do you want to continue with veg items ..? click y for yes and n for no");
			vyn = sc.next();
			
			} while(vyn.equalsIgnoreCase("y"));
			System.out.println("Total Veg Price :"+vegTotalBill);
			
			totalbill =totalbill+vegTotalBill;
			
			System.out.println("Do you want to continue with another category ? click y for yes and n for no");
			categoryn= sc.next();
			
			}
				
		
		
		
		case "nonveg" ->{ 
			
			String nvyn ="";
			double nonveg_totalbill =0;
		
			
			
		
		do {
			
			System.out.println("enter non veg item");
			System.out.println("chb -> Chicken Biryani");
			System.out.println("mb -> Mutton Biryani");
			String item = sc.next();

			System.out.println("Enter a quantity");
			int quantity = sc.nextInt();

			
			switch(item) {
			
			case "chb" -> {
				
			double chbPrice = 700;
			double itemTotal =chbPrice*quantity;
				nonveg_totalbill = nonveg_totalbill+itemTotal;
				
				orderDetails = orderDetails +
			            "Chicken Biryani  Price:₹700 Qty: " + quantity +
			            "   Total: ₹" + itemTotal + "\n";
				System.out.println("Chicken biryani"+chbPrice);

				System.out.println("Chicken biryani"+itemTotal);
			}
			
			case "mb" ->{
				

				double mbPrice = 800;
				
				double itemTotal = mbPrice*quantity;
				nonveg_totalbill = nonveg_totalbill+itemTotal;
				
				orderDetails = orderDetails +
			            "Mutton Biryani   Qty: " + quantity +
			            "   Total: ₹" + itemTotal + "\n";

				System.out.println("Mutton biryani"+itemTotal);
						} 
			
			default -> System.out.println("Invalid item");
						
			} 
			System.out.println("Do you want to continue non veg item ? click y for yes and n for no");
			nvyn = sc.next();
		

		} while(nvyn.equalsIgnoreCase("y"));
		
		System.out.println("Total nonveg Bill :"+nonveg_totalbill);
		totalbill = totalbill+nonveg_totalbill;
		System.out.println("Do you want to continue with another category ? click y for yes and n for no");
		categoryn = sc.next();
		
		
	}
		case "cd" -> {
			
			String cdyn ="";
			double coolDrinkTotalBill =0;
			
			do {
				
				System.out.println("Enter CoolDrink");
				System.out.println("Th -> ThumsUp");
				System.out.println("Coco -> Coco-cola");
				String drink = sc.next();
				
				System.out.println("Enter a quantity");
				int quantity = sc.nextInt();

				switch(drink) {
				
				case "Th" -> {
					
					double thPrice = 40;
					double itemTotal = thPrice*quantity;
					coolDrinkTotalBill = coolDrinkTotalBill+itemTotal;
					
					orderDetails = orderDetails +
				            "ThumsUP   Qty: " + quantity +
				            "   Total: ₹" + itemTotal + "\n";
							
					System.out.println("ThumsUp:"+itemTotal);
					
					
				}
				
				case "Coco" ->{
					
					double cocoPrice = 30;
					double itemTotal = cocoPrice*quantity;

					coolDrinkTotalBill = coolDrinkTotalBill+itemTotal;
					System.out.println("Coco-cola:"+ itemTotal);

					
				}
				
				default -> {
					
					System.out.println("Invalid Drink");

				}
				}
				
				System.out.println("Do you want to continue on CoolDrink..? click y for yes n for no");
				cdyn = sc.next();

				
				
				} while(cdyn.equalsIgnoreCase("y"));
				
				System.out.println("Total CoolDrink Bill :"+coolDrinkTotalBill);
				totalbill = totalbill+coolDrinkTotalBill;

				System.out.println("Do you want to continue with another category ? click y for yes and n for no");
				categoryn =sc.next();

			}
			
		case "ds"->{
			
			String dsyn ="";
			
			double DessertsTotalBill =0;
			
			do {
				
				
				System.out.println("Choose Desserts");
				System.out.println("Rs -> Rasgulla");
				System.out.println("Gulab -> Gulab Jamun");
				System.out.println("Ic-> Ice Cream");
				String dessertItem = sc.next();
				
				System.out.println("Enter a quantity");
				int quantity = sc.nextInt();

				switch(dessertItem) {
				
				
				case "Rs" ->{
					
					double raPrice = 100;
					double itemTotal = raPrice*quantity;
					
					DessertsTotalBill =DessertsTotalBill+itemTotal;
					
					orderDetails = orderDetails +
				            "Rasagulla  Qty: " + quantity +
				            "   Total: ₹" + itemTotal + "\n";
							
					System.out.println("ThumsUp:"+itemTotal);

					System.out.println("Rasgulla Bill:"+itemTotal);
					
					
		
				}
				
				
				case "Gulab" ->{
					
					double gbPrice = 150;
					double itemTotal = gbPrice*quantity;

					DessertsTotalBill = DessertsTotalBill+itemTotal;
					
					orderDetails = orderDetails +
				            "Rasagulla  Qty: " + quantity +
				            "   Total: ₹" + itemTotal + "\n";
							

					System.out.println("GulabJamun Bill:"+itemTotal);

					
				}
				
				
				case "Ic" ->{
					
					
					double icPrice =100;
					double itemTotal = icPrice*quantity;

					
					DessertsTotalBill = DessertsTotalBill+itemTotal;
					
					orderDetails = orderDetails +
				            "IceCream  Qty: " + quantity +
				            "   Total: ₹" + itemTotal + "\n";
					System.out.println("Ice Cream Bill:"+itemTotal);

					
				}
				
				default -> System.out.println("Invalid Desserts");
				
				
				
				
				}
			
			System.out.println("Do you want to continue on Desserts ..? click y for yes and n for no");
				dsyn = sc.next();

	
			}
	
			while(dsyn.equalsIgnoreCase("y"));
			
			System.out.println("Desserts TotalBill:"+DessertsTotalBill);
			totalbill = totalbill+DessertsTotalBill;
			
			System.out.println("Do you want to continue on another category ..? click y for yes and n for no");
			
			categoryn = sc.next();
			
		


			
		
		}
		
		
		
		}

	
  
	
		}	while(categoryn.equalsIgnoreCase("y"));
		double gst = totalbill*5/100;
		double finalbill = totalbill+gst;
	
	

			
		System.out.println("\n========== BILL ==========");
		System.out.println(orderDetails);
		System.out.println("--------------------------");
		
		
		System.out.println("Sub total:"+totalbill);
		System.out.println("GST(5%) :"+gst);
		
		System.out.println("------------------------------");

		
		System.out.println("FinalBill :"+finalbill);
		
		System.out.println("-----------------------------");

		
		
		System.out.println("!!Thank You Visit Again!!");

		
		sc.close();
	
	}
}
		
	


