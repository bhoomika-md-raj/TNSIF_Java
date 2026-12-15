package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient2{
	String patientId;
	String patientName;

	Patient2(String patientId, String patientName) {
		//patentId=101;
		this.patientId = patientId;
		this.patientName = patientName;
		
		System.out.println("Parent Constructor : " + patientName);
	}
	
	void details() {
		System.out.println("Patient ID : " + patientId);
		System.out.println("Patient Name : " + patientName);
	}
	
}

class InsuredPatient2 extends Patient2{
	String insuranceCompany;

	InsuredPatient2(String patientId, String patientName, String insuranceCompany) {
		super(patientId, patientName);
		this.insuranceCompany = insuranceCompany;
		System.out.println("Child constructor : " + insuranceCompany);
		
	}
	
	void details() {
		super.details();
		System.out.println("Insurance Company : " + insuranceCompany);
	}
}

public class SuperOnConstructorDemo {

	public static void main(String[] args) {
		InsuredPatient2 ip = new InsuredPatient2("PC01","Suresh", "Star Health");
		ip.details();
	}

}
