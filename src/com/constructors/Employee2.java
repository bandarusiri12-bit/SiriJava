package com.constructors;

public class Employee2 {
	
	static int employeeId;
	String employeeName;
	double salary;
	
	
	Employee2(){
		
	}
	Employee2(int employeeId,String employeeName,double salary){
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.salary=salary;
		
	}
	
	Employee2(Employee2 e){
		employeeId = e.employeeId+1;
		this.employeeId=e.employeeId;
		this.employeeName=e.employeeName;
		this.salary=e.salary;
		
		
	}
	public static void main(String[] args) {
		Employee2 e = new Employee2(101,"sirisha",9999);
		e.display();
		Employee2 e1 = new Employee2(e);
		e1.display();

	}

	void display() {
		System.out.println("employeeId is :"+employeeId);
		System.out.println("employeeName is :"+employeeName);

		System.out.println("employeesalary is :"+salary);

	}
}
