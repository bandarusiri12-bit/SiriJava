package com.controlstatements;
import java.util.Scanner;
public class ReverseOfNumber {
int reverse = 0;
	void reverse(int n) {
		for(;n>0;) {
			reverse = reverse*10+(n % 10);
			n = n / 10;
			
		}
		System.out.println(reverse);
		
	}
	
	
	
	 void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println(" Enter a  number");
		int n = sc.nextInt();
		
		reverse(n);

	}

}
