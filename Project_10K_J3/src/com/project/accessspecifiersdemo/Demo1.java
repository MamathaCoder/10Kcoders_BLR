package com.project.accessspecifiersdemo;

public class Demo1 {
public static void main(String[] args) {
        Publicdemo p=new Publicdemo();
        
        System.out.println(p.a);
        //System.out.println(p.b);//private not accessed
        System.out.println(p.s);
        System.out.println(p.w);
}
}

