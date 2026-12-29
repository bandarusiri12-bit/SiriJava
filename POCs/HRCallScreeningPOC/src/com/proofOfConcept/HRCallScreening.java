package com.proofOfConcept;

import java.util.Scanner;

public class HRCallScreening {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter your experience");
		int years = sc.nextInt();
		
		if(years>=1 && years<=3) {
			
			System.out.println("Experience criteria matched");
			
			System.out.println("Education ");
			String education =sc.next();
			if(education.equalsIgnoreCase("B.tech") || education.equalsIgnoreCase("MCA")) {
				System.out.println("Education criteria matched");

				System.out.println("Do you have knowledge in Java ");
				boolean knowledge = sc.nextBoolean();
				
				if(knowledge) {
					
					System.out.println("ok criteria matched ");

					
					System.out.println("Do you have knowledge in Spring Boot ");
					boolean SpringBootKnowledge = sc.nextBoolean();

					if(SpringBootKnowledge) {
						
						System.out.println("thats great ");

						System.out.println("What is your current Location ?");
						String Location = sc.next();

						if(Location.equalsIgnoreCase("Hyderabad")) {
							
							System.out.println(" Location Satisfied");

						
							System.out.println("What is your Notice Period ?");
							int noticePeriod = sc.nextInt();
							
							if(noticePeriod<=30) {
								
								System.out.println("Notice period satisfied");
								
								System.out.println("What is your Expected Salary ?");
								double salary =sc.nextDouble();
								
								if(salary>=5000000 && salary <= 8000000) {
									
									System.out.println("salary satisfied");

									System.out.println("Communication SKills");
									boolean communicationSkills = sc.nextBoolean();
									
									if(communicationSkills) {
										
										System.out.println("Candidate is shortlisted for HR interview");

									}

									
									
									else {
										
										System.out.println("Communication skills criteria is not met");

									}
								}

								else {
									System.out.println("expected salary beyond our budget");

									
								}

							}

							else {
								System.out.println("Notice period too long");

								
							}
							
						}
						
						else {
							
							System.out.println(" Location Criteria not  met");

						}
						
					}
					
					else {
						System.out.println("Spring Boot knowledge is required ");

						
					}
				}

				else {
					System.out.println("java knowledge is required ");

					
				}
				
			}
			
			else {
				System.out.println("Education criteria not met");

				
			}

			
		}

		else {
			
			System.out.println("Experience criteria not met");
		}
		
		sc.close();
			
			
		
	}

}
