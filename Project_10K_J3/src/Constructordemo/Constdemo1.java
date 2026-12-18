package Constructordemo;

public class Constdemo1 {
	Constdemo1(){
        System.out.println("welcome to java");
        System.out.println("default");
}
	Constdemo1(int a,int b){
        System.out.println("2 parameter ");
}
	Constdemo1(String s){
        System.out.println("one parameter");
}
	Constdemo1(int a,String f){
        System.out.println("mixed parameter");                
}
public static void main(String[] args) {
	Constdemo1  d=new Constdemo1 ();
	Constdemo1 d1=new Constdemo1 (2,"roshan");
	Constdemo1 d2=new Constdemo1 (2,5);
	Constdemo1 d3=new Constdemo1 ("raghu");
        
}
	

}
