package com.project.patternsdemo2;

public class Pattern1 {
	public static void main(String[] args) {
		int n=4;
		
		//outer loop ,to run the rosw
		for(int i=1;i<=n;i++) {
			
			//inner loop ,print spaces 
			for(int j=1;j<=n-i;j++) {
				//loop for printing starst
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println(" ");
		}
	}
}
