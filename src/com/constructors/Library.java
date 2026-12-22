package com.constructors;

public class Library {
	
	int bookId;
	String bookName;
	String author;
	double price;
	
	// no arg Constructor
	
	Library(){
		System.out.println("no arg constructor called");

	}
	
	// parameterized constructor with two values
	
	Library(int bookId,String bookName){
		System.out.println("2 parameters constructor called");

		this.bookId=bookId;
		this.bookName=bookName;
		
		
	}
	
	//parameterized constructor with four values
	
	Library(int bookId,String bookName,String author,double price){
		System.out.println("4 parameters constructor called");

		this.bookId=bookId;
		this.bookName=bookName;
		this.author=author;
		this.price=price;
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Library i=new Library();
		i.bookId=90;
		i.bookName="xyz";
		i.author="srinivas ";
		i.price=9000;
		i.display();
		
		Library i1=new Library(91,"history");
		i1.display();
		
		Library i2=new Library(92,"pscycology","apparoa",8888);
		i2.display();


	}

	void display() {
		System.out.println("bookid is :"+bookId);
		System.out.println("bookName is :"+bookName);
		System.out.println("author is :"+author);
		System.out.println("price is :"+price);
		System.out.println("****************************");




	}
}
