package com.constructors;

public class Employee1 {

	 static String companyName="google";
	String employeeName;
	double salary;
	
	
	//Employee1(){
		//System.out.println("no arg construtor called");
	//}
	
	
	
	
	Employee1(String employeeName,double salary){
		System.out.println("two arg constructor called");
		
		this.employeeName=employeeName;
		this.salary=salary;
		// this.companyName=companyName;


		
	}
	
	public static  void main(String[] args) {
		System.out.println("main method started");
		
		
		// two arg constructor
		
		Employee1 e1=new Employee1("siri",89999);
		 e1.display();
			Employee1 e2=new Employee1("suma",77999);
			e2.display();
			

		 
	}

	


void display() {
	
	System.out.println("company name :"+companyName);
	System.out.println("employee name :"+employeeName);
	System.out.println("salary :"+salary);
	System.out.println("....................");


}
}
