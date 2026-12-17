package org.tnsif.cg.c2tc.oops;

class Employee6{
	int employeeID;
	String employeeName;
	String department;
	double salary;
	
	Employee6(){
		
	}
	
	public Employee6(int employeeID, String employeeName, String department, double salary) {
		this.employeeID = employeeID;
		this.employeeName = employeeName;
		this.department = department;
		this.salary = salary;
		
		System.out.println("All details received successfully");
	}
	
	public Employee6(int employeeID, String employeeName) {
		this.employeeID  = employeeID;
		this.employeeName = employeeName;
		
		System.out.println("Employee Id and Name received successfully");
	}
	
	public Employee6(int employeeID, String employeeName, String department) {
		this.employeeID  = employeeID;
		this.employeeName = employeeName;
		this.department = department;
		
		System.out.println("Employee Id and Name along with Department received successfully");
	}
	
	void display() {
		System.out.println("Employee ID : "+employeeID+"\nEmployee Name : "+employeeName+"\nDepartment : "+department+"\nSalary : "+salary);
		System.out.println("-----------------------------------");
	}
	
}

public class ConstructorOverloadingDemo {
	
	public static void main(String[] args) {
		Employee6 e  = new Employee6();
		e.display();
		
		Employee6 e1  = new Employee6(101, "Ramesh");
		e1.display();
		
		Employee6 e2  = new Employee6(102, "Suresh", "Operations");
		e2.display();
		
		Employee6 e3  = new Employee6(103, "Bikash", "Consultancy", 33500.0);
		e3.display();
		
		
	}

}
