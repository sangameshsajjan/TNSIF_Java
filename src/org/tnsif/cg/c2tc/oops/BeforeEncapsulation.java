package org.tnsif.cg.c2tc.oops;

class Employee
{
     String name;
	 int id;
	double salary;
	
	void display()
	{
		System.out.println("EmaployeeName: "+name);
		System.out.println("ID: "+id);
		System.out.println("Salary: "+salary);
	}
}
public class BeforeEncapsulation {

	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.name="Dawood";
		emp.id=129;
		emp.salary=50000;
		emp.salary=3000;
		
		emp.display();

	}

}