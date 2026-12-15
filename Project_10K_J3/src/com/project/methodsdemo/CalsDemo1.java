package com.project.methodsdemo;

public class CalsDemo1 {
	static int add(int a,int b) {//parameters -a and b , method name- add, return type int
		return a+b; //return the values
		
	}
	
	static int add(int a,int b,int c) {//overload 
		return a+b+c;
	}
	static int add(int a) {
		return a;
	}
	
	public static void main(String[] args) {
		System.out.println(add(2,4));//values 
		System.out.println(add(7,4));
		System.out.println(add(7,9,5));
		System.out.println(add(7));
	}

}
