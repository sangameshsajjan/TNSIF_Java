package org.tnsif.cg.c2tc.static_keyword_demonstration;

//college admission
class Student{
	
	static String collegeName = "TNSIF";
	static int totalStudent = 0;
	String name;
	Student(String name){
		this.name = name;
		totalStudent++;
		
	}
	void show()
	{
		System.out.println("Name :"+name+" "+"& CollegeName :"+collegeName);
	}
}

public class StaticOnVariable {

	public static void main(String[] args) {
		
		Student student1=new Student("Ravi");
		Student student2=new Student("Meena");
		
		student1.show();
		student2.show();
		System.out.println("Total Students :"+Student.totalStudent);
		

	}

}
