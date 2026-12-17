package org.tnsif.cg.c2tc.super_this_instanceOf_demo;

class Patient{
	double consultationFee = 500;
}

class InsuredPatient extends Patient{
	double consultationFee = 100;
	
	void showFee() {
		System.out.println("Fee with Insurance : "+consultationFee);
		System.out.println("Fee without Insurance : "+ super.consultationFee);
	}
}
public class SuperKeywordDemo {
	
	public static void main(String[] args) {
		InsuredPatient ip = new InsuredPatient();
		ip.showFee();
	}

}
