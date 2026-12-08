package com.constructors;

public class Employees {
	
	int id;
	String name;
	double salary;
	
	//No Arg Constructor
	
	Employees(){
		
		System.out.println("No arg constructor called");
	}
	
	// parameterized constructor with two parameters
	
	Employees(int id ,String name){
		
		this.id=id;
		this.name=name;
		
	}

	// parameterized constructor with three parameters
	
	Employees(int id,String name,double salary){
		
		this.id=id;
		this.name=name;
		this.salary=salary;
		
	}
	 void main(String[] args) {
		System.out.println("main method started");

		Employees e1=new Employees();
		e1.id=101;
		e1.name="siri";
		e1.salary=700;
		e1.display();
		
		Employees e2=new Employees(102,"suma");
		e2.display();
		
		Employees e3=new Employees(103,"latha",9000);
		
		e3.display();
		System.out.println("main method ended");
	}
	 
	 void display() {
		 
		 System.out.println("employee id is :"+id);
		 System.out.println("employee name is :"+name);
		 System.out.println("employee salary is :"+salary);

		 System.out.println("------------------------------:");

		 
	 }

}
