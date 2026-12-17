package org.tnsif.cg.c2tc.functional_interface_demo;

@FunctionalInterface
interface Notification{
	void notifyUser(String message);
}


class EmailNotification implements Notification{

	@Override
	public void notifyUser(String message) {
		
		System.out.println("Sending Email : "+message);
		
	}
	
}

class Sms implements Notification{
	
	@Override
	public void notifyUser(String message) {
		
		System.out.println("Sending SMS : "+message);
		
	}
}
public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		
		Notification email = new EmailNotification();
		email.notifyUser("Change OF ROI from SBI");
		
		Notification sms = new Sms();
		sms.notifyUser("Home Loan Promotion");

	}

}
