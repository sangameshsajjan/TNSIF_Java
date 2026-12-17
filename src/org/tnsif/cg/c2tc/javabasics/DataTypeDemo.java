package org.tnsif.cg.c2tc.javabasics;

//Food delivery
public class DataTypeDemo {

	public static void main(String[] args) {
		
		//Primitive datatypes
		int orderId=101;
		double  price=299.99;
		boolean  isDelivered=false;
		char  rating='A';
	    float Deliverydistance=5.3f;
	    long  deliveryBoyMobile= 9876534545L;
	    byte  deliverTime=45;
	    short  resturantID=12;
	    
	    //Non-Primitive 
	    String    CustomerName="Anajali";
	    String[]  foodItems= {"Burger","Fries","Briyanni"};
	    
	    
	    System.out.println("Order Summary");
	    System.out.println("Customer Name:" + CustomerName);
	    System.out.println("Order ID:" +orderId);
	    System.out.println("RestaurantID :"+resturantID);
	    System.out.println("Delivery Boy Contact :"+deliveryBoyMobile);
	    System.out.println("Food items :");
	    for(String item:foodItems)
	    {
	    	System.out.println(" -" + item);
	    }
		System.out.println("Total price "+price);
		System.out.println("Delivery Distance "+Deliverydistance);
		System.out.println("Excpeted Time :"+deliverTime);
		System.out.println("Is Delievered :"+isDelivered);
		System.out.println("Rating :"+rating);
		

	}

}