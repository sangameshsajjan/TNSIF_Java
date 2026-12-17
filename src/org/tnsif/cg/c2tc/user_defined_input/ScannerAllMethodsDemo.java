package org.tnsif.cg.c2tc.user_defined_input;
import java.util.Scanner;

public class ScannerAllMethodsDemo {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Student details");
		System.out.println("Student Name : ");
		String name = sc.nextLine();
		System.out.println("Age : ");
		int age = sc.nextInt();
		System.out.println("Height : ");
		float height = sc.nextFloat();
		System.out.println("Are you Student?");
		boolean b = sc.nextBoolean();
		System.out.println("Enter your aadhar number : ");
		long aadhar = sc.nextLong();
		System.out.println("Enter your favorite teacher : ");
		sc.nextLine();
		String teach = sc.nextLine();
		System.out.println("Enter your Hobbies : ");
		String hobbies = sc.nextLine();
		System.out.println("Enter your reading times in hours");
		byte hr = sc.nextByte();
		System.out.println("Enter your cgpa : ");
		double cgpa = sc.nextDouble();
		System.out.println("Number of siblings : ");
		short sib = sc.nextShort();
		System.out.println("-----------------------------\nStudent details are as follows");
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Height : "+height);
		System.out.println("Is a Student? : "+b);
		System.out.println("Aadhar number : "+aadhar);
		System.out.println("Favorite Teacher : "+teach);
		System.out.println("Hobbies : "+hobbies);
		System.out.println("Study hours : "+hr);
		System.out.println("CGPA : "+cgpa);
		System.out.println("Number of Siblings : "+sib);
		System.out.println("-----------------------------");
		sc.close();
	}

}
