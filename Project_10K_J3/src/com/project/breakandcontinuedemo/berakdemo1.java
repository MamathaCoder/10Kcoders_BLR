package com.project.breakandcontinuedemo;

public class berakdemo1 {
	public static void main(String[] args) {
		for(int i1=1;i1<=10;i1++) {
			if(i1==5)
			 {
				continue;//stop the loop , stop value wont print 				
			}
			System.out.println(i1);
			
			if(i1==3) {
				break;
			}
			System.out.println(i1);
		}
	}
}
