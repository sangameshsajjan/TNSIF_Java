package org.tnsif.cg.c2tc.oops;


class BankAccount2{
	
	double balance = 20000;
	
	void deposit(double amount) {
		
		if (amount>0) {
			balance += amount;
			System.out.println("deposit successful \n available balance : "+balance);
		}
		
		else
			System.out.println("Invalid deposit initiated");
	}
	
	void bal() {
		
		System.out.println(balance);
	}
}

class SavingsAccount1 extends BankAccount2{
	
	void calculateInterest() {
		double interest = balance*5/100;
		System.out.println("calculated interest : " +interest);
	}
}


class CurretAccount extends BankAccount2{
	
	void withdraw(double amount) {
		
		double overdraftLimit=10000;
		
		if(amount<=balance+overdraftLimit)
		{
			balance=balance-amount;
			System.out.println("Withdraw successful");
			System.out.println("balance: "+balance);
			
		}
		else
		{
			System.out.println("Overdraft limit exceeded");
		}
	}
	
}

public class HierarchicalInheritanceDemo {
	
	public static void main(String[] args) {
		SavingsAccount1 obj = new SavingsAccount1();
		CurretAccount obj1 = new CurretAccount();
		
		obj.deposit(5000);
		obj.calculateInterest();
		obj.bal();
		
		obj1.bal();
		obj1.deposit(3000);
		obj1.bal();
		obj1.withdraw(12000);
		obj1.withdraw(1000);
	}
	
	

}
