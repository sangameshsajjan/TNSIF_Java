package org.tnsif.cg.c2tc.interface_demo;

public class HDFC implements Bank {
	
	double balance = 5000;

	@Override
	public void deposit(double amount) {
		if (amount>0) {
			balance += amount;
			System.out.println(amount+" Deposit successful \nAvailable Balance : "+balance);
		}
		
	}

	@Override
	public void withdraw(double amount) {
		
		if(amount>0 && amount<=(balance-1000)) {
			balance -=amount;
			System.out.println(amount+" Withdrawal successful \nAvailable Balance : "+balance);
		}
		
		else
			System.out.println("Insufficient Balance");
		
	}

	@Override
	public double getIntRate() {
		return 6.0;
	}

}
