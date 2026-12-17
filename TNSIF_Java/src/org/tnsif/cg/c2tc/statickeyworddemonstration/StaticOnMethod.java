package org.tnsif.cg.c2tc.statickeyworddemonstration;

class College{
	static void attendence() {
		System.out.println("Attendence is Mandatory");
	}
}

public class StaticOnMethod {

	public static void main(String[] args) {
		College.attendence();
		//attendence(); -> error
	}

}
