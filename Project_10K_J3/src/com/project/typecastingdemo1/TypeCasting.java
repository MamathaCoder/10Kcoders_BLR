package com.project.typecastingdemo1;

public class TypeCasting {
	public static void main(String[] args) {
		int total=7;
		int count=2;
		
		double avg=(double) total/count;//widding 
		
		System.out.println("Avg:" + avg);
		
		double bill=199.95;
		int rounded=(int)bill;//narrowing
	
		System.out.println("Turncated:" + rounded);
		
	}
}
