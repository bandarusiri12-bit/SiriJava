package com.constructors;

public class Book {
	
	String title;
	double price;
	
	
	Book(String title,double price){
		
		System.out.println("parameterized constructor called");
		this.title=title;
		this.price=price;

	}
 public static void main(String[] args) {
		System.out.println("main method started");
		
		Book b=new Book("Psychology",8999);
		b.display();

	}
 void display() {
		System.out.println("Book title is :"+title);
		System.out.println("Book price is :"+price);


	 
 }
 

}
