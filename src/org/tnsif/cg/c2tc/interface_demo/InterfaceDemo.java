package org.tnsif.cg.c2tc.interface_demo;



public class InterfaceDemo {

	public static void main(String[] args) {
		
		Bank b = new SBI();
		b.deposit(2000);
		b.withdraw(7000);
		System.out.println("Interest Rate of SBI : "+b.getIntRate());
		
		System.out.println("-----------------");
		
		b = new HDFC();
		b.deposit(2000);
		b.withdraw(7000);
		b.withdraw(6000);
		System.out.println("Interest Rate of HDFC : "+b.getIntRate());


	}

}
