package org.tnsif.cg.c2tc.manager_rules;

import org.tnsif.cg.c2tc.jrdev.KIA_AirBags;
import org.tnsif.cg.c2tc.jrdev.KIA_SpeedLimit;
import org.tnsif.cg.c2tc.srdev.KIA_Internal;

public class Manager_Rules extends KIA_AirBags{ // extends create inheritance to access protected 

		public static void main(String[] args) {
			
			KIA_AirBags air = new KIA_AirBags();
			air.disp_AirBags();
			
			KIA_SpeedLimit speed = new KIA_SpeedLimit();
			speed.disp_SpeedLimit();
			
			//KIA_AirBags no_air = new KIA_AirBags();
			//no_air.No_AirBags(); -> protected
			
			Manager_Rules no_air = new Manager_Rules();
			no_air.No_AirBags();
			
			
		}
}
