package com.project.superkeyword;

public class Payment1 {
	void process() {
        System.out.println("processing payment using standard gateway..");
}
}
class Gpay extends Payment1{
void process() {
        System.out.println("processing payment using standard gpay..");
}

void completetransation() {
        super.process();//parent class
        process();// child class
}
}

//public class SuperwithMethod {
//public static void main(String[] args) {
//Gpay g=new Gpay();
//g.completetransation();
//}
//
//}
//What is super keyword in Java?
//The super keyword in Java is used to refer to the immediate parent class object.
//
//It is mainly used in inheritance when a child class wants to access the parent class's variables, methods, or constructors.
//
//There are three main uses of the super keyword:
//1. To access parent class variables.
//2. To call parent class methods.
//3. To call parent class constructors.