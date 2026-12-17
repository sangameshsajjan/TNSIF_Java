package org.tnsif.cg.c2tc.oops;

class ShopBill{
	
	double calculateBill(double price) {
		return price;
	}
	
	double calculateBill(double price, int quantity) {
		return price * quantity;
	}
	
	double calculateBill(double price, int quantity, double disc) {
		
		double total = price*quantity;
		return total - (total*disc/100);
	}
}

public class MethodOverloadingDemo {
	
	public static void main (String[] args) {
		ShopBill bill = new ShopBill();
		System.out.println("Single Item bill : "+bill.calculateBill(200));
		System.out.println("Multiple Item bill : "+bill.calculateBill(200.0, 5));
		System.out.println("After discount Item bill : "+bill.calculateBill(200, 6,10));
	}

}
