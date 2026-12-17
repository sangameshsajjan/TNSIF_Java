package org.tnsif.cg.c2tc.oops;

class Bank3{
	void getLoanInterestRate() {
		System.out.println("General Bank Interest Rate");
	}
}

class SBIInterest extends Bank3{
//	@Override

	void getLoanInterestRate() {
		
		System.out.println("SBI Bank Interest Rate : 7.5%");
	}
}

class HdfcInterest extends Bank3{
//	@Override
	void getLoanInterestRate() {
		System.out.println("HDFC Bank Interest Rate : 8.5%");
	}
}

public class MethodOverridingDemo {

	public static void main(String[] args) {
		SBIInterest sbi = new SBIInterest();
		sbi.getLoanInterestRate();
		
		HdfcInterest hdfc = new HdfcInterest();
		hdfc.getLoanInterestRate();

	}

}
