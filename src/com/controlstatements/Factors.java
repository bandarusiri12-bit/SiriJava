package com.controlstatements;

import java.util.Scanner;

// factors 6 1,2,3,6....
// factors 7 1,7...
public class Factors {
	
	 void factorofNumber(int n) {
		
		for(int i=1;i<=n ; i++) {
			
			if(n % i ==0) {
				System.out.println(i);

				
			}
		}
		
	}
	
	

            void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a factor Number");
		int n = sc.nextInt();
		factorofNumber(n);
	
		
		

		

	}

}
