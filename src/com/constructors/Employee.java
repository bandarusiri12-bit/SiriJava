package com.constructors;

public class Employee {
	
	// no arg constructor
	
	int id;
	String name;
	double sal;
	Employee(){
		
		System.out.println("No arg constructor called");

	}
	
	Employee(int id ,String name, double sal){
		System.out.println("Parameterized  constructor called");
		this.id=id;
		this.name=name;
		this.sal=sal;

		
	}

	public static void main(String[] args) {
		
		System.out.println("main method started");
		
		Employee e1=new Employee();
		e1.id=101;
		e1.name="siri";
		e1.sal=3000;
		e1.display();
		
		// parameterized constructor
		
		Employee e2=new Employee(102,"suma",6000);
		e2.display();
		System.out.println("main method ended");


	}

	void display() {
		System.out.println("employee id :"+id);
		System.out.println("employee name :"+name);
		System.out.println("employee sal :"+sal);
		System.out.println("");



	}
	
}
