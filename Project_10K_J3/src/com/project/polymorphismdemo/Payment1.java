package com.project.polymorphismdemo;
	// demo for method overriding
	class Payment1{
	        
	        Payment1(){//constrctor method
	                
	        }
	        void makepayment() {
	                System.out.println("processing payment using method");
	        }
	}
	//subclass
	class UPIPayment extends Payment1{
	        UPIPayment(){  //Contractor cant override
	                
	        }
	        
	        @Override //Annotaions
	        void makepayment() {
	                System.out.println("payment using UPI");
	        }        
	}
	class CardPayment extends Payment1{
	        @Override
	        void makepayment() {
	                System.out.println("payment using credit card");
	        }        
	}
