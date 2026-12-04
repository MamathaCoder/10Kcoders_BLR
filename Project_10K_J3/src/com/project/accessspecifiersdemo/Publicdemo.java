package com.project.accessspecifiersdemo;

//demo for public access modifier
//private (with in class)

public class Publicdemo {
     public int a=9;  // data member // anywhere u can access 
     private String b="mamatha";
     
     char w='i';//default access specifier
     
     protected int s=7;
     
     public void display() {// function or method or member function
             System.out.println("welcome");
     }
     
     public static void main(String[] args) {
             Publicdemo p=new Publicdemo(); // object created
             
             System.out.println(p.a);
             System.out.println(p.b);
             System.out.println(p.s);
             System.out.println(p.w);
             
     }

}
