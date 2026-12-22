package com.methods;

import java.util.Scanner;
// no return type +parameters
public class Library {
	String bookName;
  int  availableBooks=4;
	int issuedBooks;
	

	 void main(String[] args) {
		System.out.println("main method started");
	

		Scanner sc =new Scanner(System.in);
		System.out.println("Enter your available books");

		int add=sc.nextInt();
		
		addBook(add);
		System.out.println("Enter your Issued books");
		int sub=sc.nextInt();
	IssueBook(sub);
	ReturnBooks();


	}
	void addBook(int add) {
		availableBooks=availableBooks+add;
		System.out.println("available books is:"+availableBooks);

	}
	void IssueBook(int sub) {
		issuedBooks=issuedBooks+sub;
		System.out.println("Issued books is:"+issuedBooks);

	}

	void ReturnBooks(){
		availableBooks=availableBooks+1;
		issuedBooks=issuedBooks-1;
		System.out.println("availableBooks:"+availableBooks );
		
		System.out.println("issuedBooks:"+issuedBooks);

	}
}
