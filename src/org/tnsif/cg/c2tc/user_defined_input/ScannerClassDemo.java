package org.tnsif.cg.c2tc.user_defined_input;
import java.util.Scanner;

public class ScannerClassDemo {
	
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Name : ");
		String name = sc.nextLine();
		System.out.println("Enter your Id : ");
		int id = sc.nextInt();
		System.out.println("Entered details are \nName : "+name+"\nID : "+id);
		sc.close();
	}

}
