package org.tnsif.cg.c2tc.oops;

class BankAccount
{
	double balance = 10000;
	
	void deposit(double amount) {
		if (amount>0) {
			balance += amount;
			System.out.println("Amount Deposited : "+ amount);
			System.out.println("Balance : "+ balance);
		}
		else 
			System.out.println("Invalid deposit amount ");
	}
	
	void withDraw(double amount) {
		if(amount > 0 && amount <= balance) {
			
			balance -= amount;
			System.out.println("	Withdrawal succesful of "+ amount);
			System.out.println("	Available balance : "+ balance);
		}
		else
			System.out.println("***Invalid withdrawal***");
	}
}

class SavingsAccount extends BankAccount{
	
	void calculateInterest() {
		
		double rate = 5.0;
		double interest = balance*rate/100;
		
		balance += interest;
		
		System.out.println("Interest amount : " +interest);
		System.out.println("Total balance : "+balance);
	}
}

public class SingleLevelInheritanceDemo {
	
	public static void main(String args[]) {
		
		SavingsAccount obj = new SavingsAccount();
		
		obj.deposit(3000);
		obj.withDraw(2000);
		obj.calculateInterest();
	}
	
	

}
