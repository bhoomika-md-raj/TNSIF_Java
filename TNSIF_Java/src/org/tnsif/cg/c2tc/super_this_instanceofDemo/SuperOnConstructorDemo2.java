package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient3{
	String patientName;

	Patient3(String patientName) {
		this.patientName = patientName;
	}
	
	void details() {
		System.out.println("Patient Name : " + patientName);
	}	
}

class InsuredPatient3 extends Patient3{
	String insuranceCompany;

	public InsuredPatient3(String patientName, String insuranceCompany) {
		super(patientName);
		this.insuranceCompany = insuranceCompany;	
	}
	
	void details() {
		super.details();
		System.out.println("Insurance Company : " + insuranceCompany);
	}
}

public class SuperOnConstructorDemo2 {
	public static void main(String[] args) {
		InsuredPatient3 ip = new InsuredPatient3("Suresh", "Star Health");
		ip.details();
	}
}
