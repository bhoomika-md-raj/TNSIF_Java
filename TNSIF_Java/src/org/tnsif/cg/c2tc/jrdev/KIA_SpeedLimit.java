package org.tnsif.cg.c2tc.jrdev;

public class KIA_SpeedLimit {
	public void disp_SpeedLimit() {
		System.out.println("All KIA have SpeedLimit");
	}
	
	private void disp_mileage() {
		System.out.println("All KIA have Mileage");
	}
	
	
	
	public static void main(String[] args) {
		KIA_AirBags air = new KIA_AirBags();
		air.No_AirBags();  // Protected
		
		//disp_mileage(); -> Cannot make a static reference to the non-static method disp_mileage() from the type KIA_SpeedLimit
		
		KIA_SpeedLimit mileage = new KIA_SpeedLimit();
		mileage.disp_mileage();
		
	}


}
