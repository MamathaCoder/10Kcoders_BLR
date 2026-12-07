package com.project.decisionstatements;

public class DecisionStatementsdemo1 {
	public static void main(String[] args) {
		int age=100;
		
		if(age==18) {// If Statement
			System.out.println("Eligible for voting yongers" + " " +age);
		}else if(age>=100) {
			System.out.println("Not Eligible for votiong elders"+ " "+ age);
		}else {
			System.out.println("Kids are not allowers ");
		}
	}
}
