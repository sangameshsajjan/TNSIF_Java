package org.tnsif.cg.c2tc.javabasics;

public class BuiltinPackageDemo {

	public static void main(String[] args) {
		String greeting="Hello World";
		System.out.println("Original String "+greeting);
		System.out.println("Uppercase String: "+greeting.toUpperCase());
		System.out.println("Lowercase String: "+greeting.toLowerCase());
		
		int max=Math.max(10,20);
		double sqrt=Math.sqrt(25.0);
		System.out.println("Max:" +max);
		System.out.println("Square root: "+sqrt);
		
	}

}