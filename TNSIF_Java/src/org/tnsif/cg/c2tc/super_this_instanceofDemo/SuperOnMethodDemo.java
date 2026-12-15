package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient1
{
	String patientId = "P201";
	String name = "Suresh";
	
	void showBill() {
		System.out.println("Patient ID : "+ patientId);
		System.out.println("Name : " + name);
	}
}

class InsuredPatient1 extends Patient1{
	String insuranceCompany = "Star Health";
	
	void showBill() {
		super.showBill();
		System.out.println("Insurance Company : " + insuranceCompany);
	}
	
}

class Discharge extends InsuredPatient1 {
	void showBill() {
		super.showBill();
		System.out.println("Bill Amount");
	}
	 
}


public class SuperOnMethodDemo {

	public static void main(String[] args) {
		
		Discharge dis = new Discharge();
		dis.showBill();
		
//		InsuredPatient1 ip = new InsuredPatient1();
//		ip.showBill();

	}

}
