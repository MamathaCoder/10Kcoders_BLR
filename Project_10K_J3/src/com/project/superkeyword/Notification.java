package com.project.superkeyword;

public class Notification {
	String message="Default notification";
	}

	class Pushnotification extends Notification{
	        String message="push notification from whstp";
	        void notification() {
	                System.out.println("child message :"+message);//first output
	                System.out.println("parent message :"+super.message);//second 
	        }
	}
//
//	public class Supervariable {
//	        public static void main(String[] args) {
//	                Pushnotification p=new Pushnotification();
//	                p.notification();
//	        }
//
//}
