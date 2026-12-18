package com.project.superkeyword;
//demo for constor methods
public class User1 {
	User1(){
        System.out.println("user account created..");
}
}
class AdminUser extends User1{
AdminUser(){
        super(); // calls user constructor 
        System.out.println("admin granted ");
}
}
//public class Superwithconstructor {
//public static void main(String[] args) {
//AdminUser a=new AdminUser();
//}
//
//}
