package org.tnsif.cg.c2tc.user_defined_input;
import java.util.Scanner;

public class AdvancedScannerMethod {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter any numeric data");
		
		while(sc.hasNext()) {
			if(sc.hasNextInt()) {
				int amt = sc.nextInt();
				System.out.println("Read input is an integer : "+amt);
				sc.nextLine();
			}
			else if (sc.hasNextDouble()) {
				double d = sc.nextDouble();
				System.out.println("Read input is a double : "+d);
				sc.nextLine();
			}
			else {
				String stringvalue =sc.next();
				System.out.println("Unkown input "+stringvalue);
			}
		}
		
		sc.close();
	}

}
