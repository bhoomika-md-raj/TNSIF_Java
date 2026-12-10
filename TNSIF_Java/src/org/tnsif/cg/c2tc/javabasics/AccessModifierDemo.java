package org.tnsif.cg.c2tc.javabasics;

import org.tnsif.cg.c2tc.jrdev.KIA_AirBags;
import org.tnsif.cg.c2tc.jrdev.KIA_SpeedLimit;
import org.tnsif.cg.c2tc.manager_rules.Manager_Rules;

public class AccessModifierDemo extends KIA_AirBags{ // extends create inheritance to access protected 

	public static void main(String[] args) {
		
		KIA_AirBags air = new KIA_AirBags();
		air.disp_AirBags(); //public , access anywhere in the project
		
		KIA_SpeedLimit speed = new KIA_SpeedLimit();
		speed.disp_SpeedLimit(); //public
		
		
		//KIA_AirBags no_air = new KIA_AirBags();
		//no_air.No_AirBags(); -> protected, access only within same package, to access outside we need to use extends (subclass)
		//we need to use extends to create inheritance to access protected
		
//		KIA_SpeedLimit mileage = new KIA_SpeedLimit();
//		mileage.disp_mileage(); -> private , not able to access outside the class and package
		
		AccessModifierDemo no_air = new AccessModifierDemo();
		no_air.No_AirBags();
		
	}
}
