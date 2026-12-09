package org.tnsif.cg.c2tc.srdev;

import org.tnsif.cg.c2tc.jrdev.*;

public class KIA_Internal {

	public static void main(String[] args) {
		
		KIA_AirBags air = new KIA_AirBags();
		air.disp_AirBags();
		
		KIA_SpeedLimit speed = new KIA_SpeedLimit(); 
		speed.disp_SpeedLimit(); // public , access anywhere in the project
		
		//KIA_AirBags no_air = new KIA_AirBags();
		//no_air.No_AirBags(); -> protected , access only within same package
		//we need to use extends to create inheritance to access protected
		
//		KIA_SpeedLimit mileage = new KIA_SpeedLimit();
//		mileage.disp_mileage(); -> private , not able to access outside the class and package

		}

}
