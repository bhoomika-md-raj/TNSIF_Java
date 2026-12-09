package org.tnsif.cg.c2tc.jrdev;

public class AccessModifierDemoPro {
	protected void disp_AirBags() {
		System.out.println("All KIA have AirBags");
	}
	
	public static void main(String[] args) {
		KIA_AirBags air = new KIA_AirBags();
		air.No_AirBags();  // Protected
		
		
		KIA_SpeedLimit speed = new KIA_SpeedLimit();
		speed.disp_SpeedLimit(); 
		

//		KIA_SpeedLimit mileage = new KIA_SpeedLimit();
//		mileage.disp_mileage(); -> private , cannot access outside the class
		//ERROR -> The method disp_mileage() from the type KIA_SpeedLimit is not visible

	}

}
