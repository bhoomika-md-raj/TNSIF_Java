package org.tnsif.cg.c2tc.statickeyworddemonstration;

class Ludo{
	static int maxPlayers = 4;
	static int minPlayers = 2;
	String player;

	static {
		System.out.println("Instructions");
	}
	
	static {
		System.out.println("Maximum Players : " + maxPlayers);
	}
	
	static {
		System.out.println("Minimum Players : " + Ludo.minPlayers);
	}
	
	Ludo(String player){
		this. player = player;
	}
	
	void show() {
		System.out.println("Player Name : "+ player);
	}
}


public class StaticBlockDemo {

	public static void main(String[] args) {
		Ludo l1 = new Ludo("Ram");
		
		System.out.println("--------------------");
		System.out.println("Game Started...");
		
		l1.show();
	}

}
