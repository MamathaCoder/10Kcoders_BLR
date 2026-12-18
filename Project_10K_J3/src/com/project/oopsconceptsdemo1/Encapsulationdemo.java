package com.project.oopsconceptsdemo1;

public class Encapsulationdemo {
	 int serialnumber;// properties or data member
     String name; // Declaration 
     int age;
     
     void show() {  // member function 
             System.out.println(serialnumber +" "+name+" "+age);
     }
     
     public static void main(String[] args) {
             Encapsulationdemo e=new Encapsulationdemo();//creating obj 
             e.serialnumber=9;//intialing values
             e.name="Maggie";
             e.age=56;
             
             e.show();//call the method
     }

}
