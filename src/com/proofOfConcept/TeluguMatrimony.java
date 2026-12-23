package com.proofOfConcept;
import java.util.Scanner;
public class TeluguMatrimony {

	public static void main(String[] args) {
		
		System.out.println("Telugu Matrimony Website");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
		int age = sc.nextInt();
		
		if(age >=25 && age<=30) {
			
			System.out.println("Nice to meet you");
			
			System.out.println("Enter your Eductaion");
			String education = sc.next();
			
			if(education.equalsIgnoreCase("B.tech") ) {
				
				System.out.println("Education is matched");

				
				System.out.println("Enter your Job Status");
				boolean jobStatus = sc.nextBoolean();
				
				if(jobStatus) {
					
					
					System.out.println("job status matched for profile");

					
					System.out.println("Enter your Location");
					String Location = sc.next();
					
					if(Location.equals("Hyderabad")) {
						
						System.out.println(" Location matched for profile");
						
						System.out.println("Enter your Income");
						double income = sc.nextDouble();
						
						if(income>5000000 && income<=6500000) {
							
							System.out.println(" Nice lets continue our discussion");

							System.out.println(" Enter your experience years");
							int years = sc.nextInt();
							
							if(years>=5 && years<=7) {
								
								System.out.println(" OK experience matched");
								
								System.out.println("Do you have siblings");
							boolean sib = sc.nextBoolean();
								
								
								if(sib ){
									
									System.out.println(" ok good ");

									
									System.out.println("Enter your height");
									double height = sc.nextDouble();
									
									
									if(height >=5.6 && height <=6) {
										
										System.out.println("height is matched for profile");

									}
									
									else {
										
										System.out.println("height is not matched for profile");

										
									}
									
								}
								
								else {
									
									System.out.println(" ok it is fine ");
	
								}

							}

							else {
								System.out.println(" OK experience not  matched");

								
							}
							
						}
							
						else {
							
							System.out.println(" Good bye focus on carrer plan");

						}

						

					}
					
					else {
						System.out.println(" Location not matched for profile");

						
					}

					
				}

				else {
					
					System.out.println("job status not matched for profile");

					
				}
				
				
				
			}
			
			else {
				
				System.out.println("Education criteria not matched");

			}

		}
	
		else {
			
			System.out.println("Good BYE");

		}
			
		
		
	}

}
