package com.constructors;

class Animal {
	
	String breed=null;
	int age=0;

	public static void main(String[] args) {

		System.out.println("Animal main method started");
		System.out.println("Animal main method ended");
		

		
	}
}


public class Dog extends Animal  {
	
	String breed="German Sheperd";
	int age=20;


	public static void main(String[] args) {
		System.out.println("dog main method started");

		Dog d = new Dog();
		d.display();

	}
		
		void display() {
			
			// super is a keyword to invoke parent class object data members
			System.out.println("breed is: "+ super.breed);
			System.out.println("age is: "+ super.age);

			// child class 
			
			System.out.println("breed is: "+ breed);
			System.out.println("age is: "+ age);

			System.out.println("breed is: "+ this.breed); 
			System.out.println("age is: "+ this.age);



			

		}

}
		

