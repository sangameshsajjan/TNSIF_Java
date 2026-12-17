package org.tnsif.cg.c2tc.final_keyword_demonstration;



public class FinalOnVariable {

	public static void main(String[] args) {
		
		final String bankName = "ICICI Bank";
		final double minBal = 1000;
		final long accountNum = 556842011;
		
		double balance = 5000;
		double withdrawal = 3000;
		
		System.out.println("Bank : "+bankName);
		System.out.println("Account Number : "+accountNum);
		
		if(balance - withdrawal >= minBal) {
			balance -= withdrawal;
			System.out.println("Successfully withdrawn amount of Rupees "+withdrawal);
			
		}
		else
			System.out.println("Insufficient Balance");
		
		System.out.println("Available Balance : "+balance);
				

	}

}
