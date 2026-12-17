package org.tnsif.cg.c2tc.final_keyword_demonstration;

//class Bakery{
//	final void bake() {
//		System.out.println("We bake 100% natural ingredients with no preservatives and zero maida");
//	}
//}
//
//class IyengarBakery extends Bakery{
//	
//	void bakeCake() {
//		super.bake();
//		System.out.println("We bake pure vegetarian cakes");
//	}
//}

class Bank1{
	
	final void showBankRules() {
		System.out.println("Minimum balance to be maintained is Rs. 1000");
	}
	void interest() {
		System.out.println("The fixed annual interest rate is 5.5%");
	}
}

class ICICI extends Bank1{
	void interest() {
		super.interest();
		System.out.println("Saving interrest rates for this quarter is 6%");
	}
	
//	void showBankRules() {
//		
//	}
}

public class FinalOnMethod {
	
	public static void main(String[] args) {
		
//		IyengarBakery ib = new IyengarBakery();
//		ib.bakeCake();
		
		ICICI sb = new ICICI();
		
		sb.showBankRules();
		sb.interest();
		
	}

}
