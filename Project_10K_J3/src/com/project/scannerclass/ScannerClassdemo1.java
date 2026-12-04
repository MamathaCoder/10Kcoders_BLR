package com.project.scannerclass;

import java.util.Scanner;// importing of scanner class

public class ScannerClassdemo1 {
	public static void main(String[] args) {
//		int a=10;
//		int b=20;
//		
//		int sum=a+b;
//		
//		System.out.println("Sum of 2 Numbers:" + sum);
		
		//Scanner class 
		
		Scanner sc=new Scanner(System.in); // syntax of scanner
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int sum=a+b;
		
		System.out.println("Sum of 2 Numbers:" + sum);
		
		//sc.close();
	}

}
