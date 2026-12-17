package org.tnsif.cg.c2tc.final_keyword_demonstration;

final class Bank2{
	 void showBankRules() {
		System.out.println("Minimum balance to be maintaines is Rs. 500");
	}
	void interest() {
		System.out.println("The fixed annual interest rate is 5.5%");
	}
}

//class ICICI1 extends Bank2
class ICICI1
{
	void interest() {
		
		System.out.println("Saving interrest rates for this quarter is 6%");
	}
	
}

public class FinalOnClass {

	public static void main(String[] args) {
		
		Bank2 b = new Bank2();
		ICICI1 ic = new ICICI1();
		
		b.showBankRules();
		b.interest();
		ic.interest();

	}

}
