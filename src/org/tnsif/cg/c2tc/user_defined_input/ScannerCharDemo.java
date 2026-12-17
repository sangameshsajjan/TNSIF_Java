package org.tnsif.cg.c2tc.user_defined_input;
import java.util.Scanner;

public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a word to read a single character : ");
		char c= sc.next().charAt(0);
		
		System.out.println("The character read is : "+c);
		
		sc.close();

	}

}
