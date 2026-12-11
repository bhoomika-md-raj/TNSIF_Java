package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Patient
{
	double consultationFee = 500;
}

class InsuredPatient extends Patient
{
	double consultationFee = 100;
	
	void showFee()
	{
		System.out.println("Fee with insurance : "+ consultationFee);
		System.out.println("Normal Fee : " + super.consultationFee);
	}
}

public class SuperOnVariableDemo {

	public static void main(String[] args) {
		
		InsuredPatient insuredpatient = new InsuredPatient();
		insuredpatient.showFee();
		
	}

}
