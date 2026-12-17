package org.tnsif.cg.c2tc.super_this_instanceOf_demo;

class Person{
	private int age ;
	private String name;
	
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	void displayDetails()
	{
		System.out.println("Name :"+ name);
		System.out.println("Age :"+age);
	}
	
	
}

public class ThisDemo1 {
	
	public static void main(String[] args) {
		
		Person p1 = new Person();
		p1.setName("Joe Biden");
		p1.setAge(36);
		
		Person p2 = new Person();
		p2.setName("Roger Binny");
		p2.setAge(56);
		
		System.out.println("First Person Details");
		p1.displayDetails();
		
		System.out.println("Second Person Details");
		p2.displayDetails();
	}

}
