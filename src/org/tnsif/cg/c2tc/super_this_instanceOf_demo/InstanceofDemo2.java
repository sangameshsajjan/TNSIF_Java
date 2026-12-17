package org.tnsif.cg.c2tc.super_this_instanceOf_demo;

class PaymentMethod{
	void makePayment() {
		System.out.println("Processing payment");
	}
}

class CreditCard extends PaymentMethod{
	
	void swipe() {
		System.out.println("Swipe the Card");
	}
}

class Paypal extends PaymentMethod{
	
	void login() {
		System.out.println("Login to your paypal account");
	}
}

public class InstanceofDemo2 {
	
	public static void main(String[] args) {
		PaymentMethod payment=new PaymentMethod();
		
		payment=new Paypal();
		
		if(payment instanceof CreditCard)
		{
			CreditCard cc=(CreditCard)payment;
			cc.swipe();
		}
		else if(payment instanceof Paypal)
		{
			Paypal pp=(Paypal)payment;
			pp.login();
			
	}
		
	}
	
	

}
