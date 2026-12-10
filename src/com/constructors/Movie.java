package com.constructors;

public class Movie {
	
	String movieName;
	String language;
	String duration;
	double ticketprice;
	
	
	public Movie( String movieName, String language,String duration,double ticketprice) {
		this.movieName=movieName;
		this.language=language;
		this.duration=duration;
		this.ticketprice=ticketprice;
	

		
	}
	
	public Movie(String movieName, String language,String duration) {
		
		this(movieName,language,duration,900);
		

	}
	
	public Movie(String movieName, String language ) {
		
		this(movieName,language,"3hrs");
		

		
	}
	
	public Movie(String movieName) {
		this(movieName,"telugu");
		

		
		
	}
	
	
	public Movie() {
		
		this("RRR");
		
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Movie m = new Movie();
		m.movieInfo();
		
		Movie m1=new Movie("Pushpa2");
		m1.movieInfo();
		
		Movie m2=new Movie("Akasham","english");
		m2.movieInfo();

	}

	
	void movieInfo() {
		
		System.out.println("movie name is :"+movieName);
		System.out.println("language is :"+language);
		System.out.println("duration is :"+duration);
		System.out.println("ticket price is :"+ticketprice);
		System.out.println("****************************");




	}
	
}
