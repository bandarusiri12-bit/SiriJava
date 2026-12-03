package com.methods;
import java.util.Scanner;
import java.math.BigInteger;
 // import java.math.BigDecimal;
public class MethodsDemo {

	 void main(String[] args) {
		System.out.println("main method started");
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your first name:");
		String fname=sc.nextLine();
		
		System.out.println("Enter your lastname:");
		String lname=sc.next();
		getFullname(fname,lname);
		
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		getAge(age);
		
		System.out.println("Enter your gender:");
		char gen =sc.next().charAt(0);
		getGen(gen);

		
		System.out.println("Enter your height:");
		float H=sc.nextFloat();
		getHeight(H);
		
		System.out.println("Enter your Weight:");
		double d =sc.nextDouble();
		getWeight(d);
		
		System.out.println("Enter your colour:");
		String c =sc.next();
		getColor(c);
		
		System.out.println("Enter your 10th marks:");
		int m=sc.nextInt();
		get10THMarks(m);
		
		System.out.println("Enter your Inter marks :");
		float f=sc.nextFloat();
		getInterMarks(f);
		
		System.out.println("Enter your Engineering marks:");
		short s =sc.nextShort();
		getEngMarks(s);
		
		System.out.println("Enter your College name:");
		String s1 =sc.next();
		getCollegeName(s1);
		
		System.out.println("Enter your Address:");
		String s2=sc.next();
		getAddress(s2);
		

		System.out.println("Enter your AdharNumber:");
		BigInteger b=sc.nextBigInteger();
		getAdharNumber(b);

		System.out.println("Enter your Pincode:");
		long p =sc.nextLong();
		getPincode(p);

		
		System.out.println("Enter your Date of Birth:");
		String d1=sc.next();
		displayDateofBirth(d1);

	
		System.out.println("Enter your Place of Birth:");
		String d2=sc.next();
		displayPlaceofBirth(d2);

		System.out.println("Enter your Nationality:");
		String n=sc.next();
		displayNationality(n);

		System.out.println("Enter your State:");
		String s3=sc.next();
		displayState(s1);

		System.out.println("Enter your District:");
		String d3=sc.next();
		displayDistrict(d3);

		System.out.println("Enter your City:");
		String C=sc.next();
		displayCity(C);

		System.out.println("Enter your Native:");
		String N =sc.next();
		displayNative(N);
		
		System.out.println("Enter your Language");
		String L =sc.next();
		displayLanguage(L);
		
		System.out.println("Enter your Hobbies");
		String H1 =sc.next();
		displayHobbies(H1);
		
		System.out.println("Enter your Strengths");
		String S=sc.next();
		displayStrengths(S);

		System.out.println("Enter your Weakness");
		String W=sc.next();
		displayWeakness(W);

		System.out.println("Enter your Goal");
		String G =sc.next();
		displayGoal(G);
		
		System.out.println("Enter your Carrer Goal");
		String G1 =sc.next();
		displayCarrerGoal(G1);

		System.out.println("Enter about me");
		String ab =sc.next();
		displayAboutme(ab);

		System.out.println("Enter Qualification");
		String Q =sc.next();
		displayQualification(Q);
		
		System.out.println("Enter your Degree");
		String dg=sc.next();
		displayDegree(dg);
		
		System.out.println("Enter your Branch");
		String br=sc.next();
		displayBranch(br);
		
		System.out.println("Enter your Passedout year");
		int pr=sc.nextInt();
		displayPassedout(pr);
		
		System.out.println("Enter your Percentage");
		float per=sc.nextFloat();
		displayPercentage(per);
		
		
		System.out.println("Enter your CGPA");
		float cg=sc.nextFloat();
		displayCGPA(cg);
		
		System.out.println("Enter your School");
		String sh=sc.next();
		displaySchool(sh);
		
		System.out.println("Enter your 10th class memory");
		String t=sc.next();
		displayTenthClass(t);
		
		
		System.out.println("Enter your Education Details");
		String ed=sc.next();
		displayEducationdetails(ed);
		
		
		System.out.println("Enter your Academic Skills");
		String as=sc.next();
		displayAcademicSkills(as);
		
		System.out.println("Enter your Favourite Subject");
		String fs=sc.next();
		displayFavouriteSub(fs);
		
		
		System.out.println("Enter your Technical Subject");
		String ts=sc.next();
		displayTechnicalSub(ts);
		
		
		System.out.println("Enter your Academic Skills");
		String ad=sc.next();
		displayAcademics(ad);
		
		
		System.out.println("Enter your Certification");
		String ce=sc.next();
		displayCertification(ce);
		
		
		System.out.println("Enter your Course");
		String ds=sc.next();
		displayCourse(ds);
		
		
		System.out.println("Enter your training");
		String tr=sc.next();
		displayTraining(tr);
		
		System.out.println("Enter your job");
		String j=sc.next();
		displayJob(j);
		
		
		
		System.out.println("Enter your job preference");
		String jp=sc.next();
		displayJobPre(jp);
		
		
		
		System.out.println("Enter your Experience");
		String ex=sc.next();
		displayExperience(ex);
		
		
		System.out.println("Enter your Internship");
		String in=sc.next();
		displayInternship(in);
		
		
		
		System.out.println("Enter your Project");
		String pr1=sc.next();
		displayProject(pr1);
		
		
		System.out.println("Enter your Project NAME");
		String pr2=sc.next();
		displayProjectName(pr2);
		
		
		System.out.println("Enter your Project description");
		String pr3=sc.next();
		displayProjectDescription( pr3);
		
		
		
		
		System.out.println("Enter your Project tools");
		String pr4=sc.next();
		displayProjectTools(pr4);
		
		
		System.out.println("Enter your Project role");
		String pr5=sc.next();
		displayProjectRole( pr5);
		

		System.out.println("Enter your Project desc");
		String pr6=sc.next();
		displayProjectDuration( pr6);
		

		System.out.println("Enter your team size");
		byte pr7=sc.nextByte();
		displayTeamSize(pr7);
		
		
		
		System.out.println("Enter your Fav movie");
		String m1=sc.next();
		displayMovie( m1);
		
	
		System.out.println("Enter your Fav food");
		String m2=sc.next();
		displayFood( m2);
		
		
		System.out.println("Enter your Fav song");
		String m3=sc.next();
		displaySong( m3);
		
		
		System.out.println("Enter your Fav actor");
		String m4=sc.next();
		displayActor( m4);
		
		System.out.println("Enter your Fav actress");
		String m5=sc.next();
		displayActress(m5);
		
		
		System.out.println("Enter your Fav game");
		String m6=sc.next();
		displayGame( m6);
		
		
		System.out.println("Enter your Fav place");
		String m7=sc.next();
		displayPlace( m7) ;
		
		
		System.out.println("Enter your Fav book");
		String m8=sc.next();
		displayBook( m8);
		
		System.out.println("Enter your Fav person");
		String m9=sc.next();
		displayPerson( m9);
		
		
		System.out.println("Enter your Fav park");
		String p9=sc.next();
		displayPark( p9);
		
		
		
		System.out.println("Enter your Fav animal");
		String p8=sc.next();
		displayPark(p8);
		
		
		System.out.println("Enter your Fav bird");
		String p7=sc.next();
		displayBird( p7);
		
		
		
		System.out.println("Enter your Future plan");
		String p6=sc.next();
		
		displayPlan( p6); 
		
		
		System.out.println("Enter your Fav Fruit");
		String fp=sc.next();
		
		displayFruit( fp);
		
		
		
	}
	
	void getFullname(String fname,String lname) {
		
		String fullname = fname +"" +lname;
		
		System.out.println("Fullname is :"+ fullname);

	}
	
	void getAge(int age) {
		
		System.out.println("My age is  :"+ age);

	}
	
	void getGen(char gen) {
		
		System.out.println("My gender is  :"+ gen);

	}
	
     void getHeight(float H) {
 		System.out.println("My height is  :"+ H);

    	 
     }
     
     void getWeight(double d) {
  		System.out.println("My Weight is  :"+ d);

    	 
     }
     
     void getColor(String c) {
   		System.out.println("My colour is  "+ c);

    	
     }
     
     void get10THMarks(int m) {
    	 
    		System.out.println("My 10th marks is :"+ m);

    	 
    	 
     }
     
     void getInterMarks(float f) {
 		System.out.println("My  Inter marks is  :"+ f);

    	 
     }
     
     void getEngMarks(short s) {
    	 
  		System.out.println("My Engineering marks is  :"+ s);

    	 
     }
     
     void getCollegeName(String s1) {
    	 
   		System.out.println("My College name is  :"+ s1);

     }
     void getAddress(String s2) {
    		System.out.println("My Address is  :"+ s2);

     }
     
     void getAdharNumber(BigInteger b) {
    	 
 		System.out.println("My AdharNumber is  :"+ b);

    	 
     }
     
     void getPincode(long p) {
  		System.out.println("Pincode is  :"+ p);

    	 
     }
     
     void displayDateofBirth(String  d1) {
    	 System.out.println("My date of birth is:"+d1);
    	 
     }
     
     void displayPlaceofBirth(String d2) {
    	 
    	 System.out.println("My Place of birth is:"+d2);

     }
     
     void displayNationality(String n) {
    	 System.out.println("My Nationality is:"+n);

    	 
     }
     
     void displayState(String s3) {
    	 System.out.println("My State is:"+s3);

     }
     
     void displayDistrict(String d3) {
    	 System.out.println("My District is :"+d3);
     }
     
     void displayCity(String C) {
    	 System.out.println("My City is :"+C);

    	 
     }
     void displayNative(String N) {
    	 
    	 System.out.println("My Native is :"+N);

     }
     
     void displayLanguage(String L) {
    	 System.out.println("My Language is :"+L);

     }
     
     void displayHobbies(String H1) {
    	 System.out.println("My Hobbies is :"+H1);

    	 
     }
     
    void displayStrengths(String S) {
   	 System.out.println("My Strengths is :"+S);

    }
    
    void displayWeakness(String W) {
      	 System.out.println("My Weakness is :"+W);

    }
    void displayGoal(String G) {
     	 System.out.println("My Goal is :"+G);
}
    void displayCarrerGoal(String G1) {
    	 System.out.println("My Carrer Goal is :"+G1);
}
    
    void displayAboutme(String ab) {
    	
   	 System.out.println("About me :"+ab);
}
    
    void displayQualification(String Q) {
      	 System.out.println(" qualification :"+Q);
   }
    
  
    void displayDegree(String dg) {
     	 System.out.println(" Degree :"+dg);
  }
    
 
    void displayBranch(String br) {
    	 System.out.println(" Branch :"+br);
 }
    
    void displayPassedout(int pr) {
   	 System.out.println(" passed out year :"+pr);
}
    
    
    void displayPercentage(float per) {
      	 System.out.println(" percentage :"+per);
   }
    
    
    void displayCGPA(float cg) {
    	
     	 System.out.println(" your CGPA :"+cg);
  }
   
    
    void displaySchool(String sh) {
    	
    	 System.out.println(" your School :"+sh);
 }
    
    void displayTenthClass(String t) {
    	System.out.println(" tenthclass memory :"+t);
    	
    }
  
    void displayEducationdetails(String ed) {
    	
    	System.out.println(" Eductaion details :"+ed);
    }
    
      void displayAcademicSkills(String sk) {
    	
    	System.out.println(" Academic Skills :"+sk);
    }
    
      
      
      void displayFavouriteSub(String fs) {
      	
      	System.out.println(" Favourite Sub :"+fs);
      }
      
      void displayTechnicalSub(String ts) {
        	
        	System.out.println(" Technical Sub :"+ts);
        }
        
        
      void displayAcademics(String ad) {
      	
      	System.out.println(" Academic achievement :"+ad);
      }
      
      
      void displayCertification(String ce) {
        	
        	System.out.println("CERTIFICATION :"+ce);
        }
        
        
      void displayCourse(String ds) {
      	
      	System.out.println("Course :"+ds);
      }
      
      void displayTraining(String tr) {
      	
      	System.out.println("training :"+tr);
      }
      
      
      void displayJob(String j) {
      	
      	System.out.println("job role :"+j);
      }
      
      
      
      void displayJobPre(String jp) {
      	
      	System.out.println(" JobPREFERENCE :"+jp);
      }
      
        
      void displayExperience(String ex) {
        	
        	System.out.println(" Experience :"+ex);
        }
        
      
      void displayInternship(String in) {
      	
      	System.out.println(" your Internship :"+in);
      }
      
      void displayProject(String pr1) {
        	
        	System.out.println(" project :"+pr1);
        }
        
      void displayProjectName(String pr2) {
      	
      	System.out.println(" project NAME :"+pr2);
      }
      
      
      void displayProjectDescription(String pr3) {
        	
        	System.out.println(" project description :"+pr3);
        }
      
      
      
      
      void displayProjectTools(String pr4) {
        	
        	System.out.println(" project tools :"+pr4);
        }
     
      
      void displayProjectRole(String pr5) {
      	
      	System.out.println(" project role :"+pr5);
      }
   
      
      
      void displayProjectDuration(String pr6) {
        	
        	System.out.println(" project Duration :"+pr6);
        }
     
      void displayTeamSize(byte pr7) {
      	
      	System.out.println(" team size:"+pr7);
      }
      
      
      
      void displayMovie(String m1) {
        	
        	System.out.println(" Fav MOVIE:"+m1);
        }
        
      void displayFood(String m2) {
      	
      	System.out.println(" Fav food:"+m2);
      }
      
      
      void displaySong(String m3) {
        	
        	System.out.println(" Fav Song:"+m3);
       
      }
      
      
      void displayActor(String m4) {
      	
      	System.out.println(" Fav Actor:"+m4);
     
    }
      
      
      
      void displayActress(String m5) {
        	
        	System.out.println(" Fav Actress:"+m5);
       
      }
      
      
      void displayGame(String m6) {
      	
      	System.out.println(" Fav Game:"+m6);
     
    }
    
      void displayPlace(String m7) {
        	
        	System.out.println(" Fav Place:"+m7);
       
      }
    
      
      void displayBook(String m8) {
      	
      	System.out.println(" Fav Book:"+m8);
     
    }
  
      
      
      void displayPerson(String m9) {
        	
        	System.out.println(" Fav Person:"+m9);
       
      }
    
      
      
      void displayPark(String p9) {
      	
      	System.out.println(" Fav Park:"+p9);
     
    }
      
      
      void displayAnimal(String p8) {
        	
        	System.out.println(" Fav animal:"+p8);
       
      }
        
      
      void displayBird(String p7) {
      	
      	System.out.println(" Fav bird:"+p7);
     
    }
      
      
      void displayPlan(String p6) {
        	
        	System.out.println(" plan about ur future:"+p6);
       
      }
        
      void displayFruit(String fp) {
      	
      	System.out.println(" Fav FRUIT:"+fp);
     
    }
}





