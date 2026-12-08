package com.constructors;

public class Student {
	
	// whenever java program does not contain any constructor java compiler creates the default constructor which we cannot see
	// why constructors :
	
	// what is constructor: special method same like our class name with out any return type
	//i) default constructor : java compiler creates the default constructor
	
	//ii) No-arg Constructor
	
	int id;
	String name;
	
	Student (){
		
		System.out.println("No-arg constructor called");
	}
	// parameterized constructor
	// this is a keyword to invoke current class object data members
	
	Student ( int Studentid ,String Studentname){
		System.out.println("Parameterized constructor called");
		
		// this.id=id;
		 // this.name=name;
		id=Studentid;
		name=Studentname;
		
		
	}

        void main(String[] args) {
		
		System.out.println("main method started");
		
		Student s1=new Student();

		s1.id=101;
		s1.name="Sirisha";
		s1.studentInfo();
	

	//Whenever we want to assign the values while creating an object then we choose parameterized constructor
	Student s2=new Student(102,"Ramya");
	s2.studentInfo();
	
        }
	
	void studentInfo() {
		System.out.println("student id is:"+id);
		System.out.println("student name is:"+name);
		System.out.println("..................");


		
	}
	

	}


