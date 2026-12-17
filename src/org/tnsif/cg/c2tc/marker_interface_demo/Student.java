package org.tnsif.cg.c2tc.marker_interface_demo;

public class Student implements Registration{

	@SuppressWarnings("unused")
	private int id;
	@SuppressWarnings("unused")
	private  String name;
	@SuppressWarnings("unused")
	private  double fees;
	@SuppressWarnings("unused")
	private String course;
	
	public Student(int id, String name, double fees, String course){
		
		this.id = id;
		this.name = name;
		this.fees = fees;
		this.course = course;
	}
	
	

}
