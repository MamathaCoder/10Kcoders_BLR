package com.project.switchdemo;

public class Switchdemo1 {
	public static void main(String[] args) {
		int n;
		//I need to print my holiday 
		
		switch(n=5) {
			case 1: System.out.println("Sunday");
		            break;// break the stmt 
		    
			case 2: System.out.println("Monday");
		            break;// break the stmt
		    
			case 3: System.out.println("Tueday");
		            break;// break the stmt
		    
			case 4: System.out.println("Wednesday");
		            break;// break the stmt
		    
			case 5: System.out.println("Thursday");
		            break;// break the stmt
		    
			case 6: System.out.println("Friday");
		            break;// break the stmt
		    
			case 7: System.out.println("Saturday");
		            break;// break the stmt
		    
		    default: 
		    	System.out.println("Invallid day selection");
		
		}
		
	}

}
