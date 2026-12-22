package com.constructors;

public class Movies {
	
	String directorName;
	String heroName;
	String heroieneName;
	double budget;
	
	Movies(){
		
	}
	
	Movies(String directorName,String heroName,String heroieneName,double budget){
		this.directorName=directorName;
		this.heroName=heroName;
		this.heroieneName=heroieneName;
		this.budget=budget;
	}
	
	Movies(Movies m){
		
		this.directorName=m.directorName;
		this.heroName=m.heroName;
		this.heroieneName=m.heroieneName;
		this.budget=m.budget;
		
	}

	public static void main(String[] args) {
		
		System.out.println("main method started");
		Movies m = new Movies();
		m.display();
		Movies m1 = new Movies("Rajamouli","mahesh","samantha",456787);
		m1.display();
		Movies m2=new Movies(m1);
		m2.display();

	}
	
	void display() {
		System.out.println("director is "+directorName);
		System.out.println("hero is "+heroName);
		System.out.println("heroine is "+heroieneName);
		System.out.println("budget is "+budget);
		System.out.println(" ");




		
	}

}
