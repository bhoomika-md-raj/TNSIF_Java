package org.tnsif.cg.c2tc.srdev;

//Full qualified name -> connect packages

public class KIA {

	public static void main(String[] args) {
		
		org.tnsif.cg.c2tc.jrdev.KIA_AirBags air = new org.tnsif.cg.c2tc.jrdev.KIA_AirBags();
		air.disp_AirBags();
		
		org.tnsif.cg.c2tc.jrdev.KIA_SpeedLimit speed = new org.tnsif.cg.c2tc.jrdev.KIA_SpeedLimit();
		speed.disp_SpeedLimit();

	}

}
