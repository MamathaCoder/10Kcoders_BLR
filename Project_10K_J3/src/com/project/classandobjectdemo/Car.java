package com.project.classandobjectdemo;

public class Car<display> {// declaration of class 
    private static final String Toyota = null;//fields or data memebrs or attributes 
	private static final int A = 0;
	static String make;
	static int model;
	static int year;
	
	static void display() {//method or function or member function
		System.out.println();
		
	}
	
	
	public static void main(String[] args) {
		Car obj=new Car();//declaring a object  or creating a object
		
		obj.make=Toyota;
		obj.model=A;
		obj.year=2006;
		
		Car.display();
		
		System.out.println("Car Make: " + make); 
		System.out.println("Car Model: " + model); 
		System.out.println("Car Year: " + year);
		System.out.println(make+"  "+model+"  "+year); 	
		
	}

}
