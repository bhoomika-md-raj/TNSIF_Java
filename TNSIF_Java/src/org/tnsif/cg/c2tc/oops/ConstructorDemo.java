package org.tnsif.cg.c2tc.oops;

class PUBGPlayer
{
	int playerId;
	String playerName;
	String playerType;
	int health;
	
	PUBGPlayer() { //default constructor
		
		playerId = playerId;
		playerName = playerName;
		playerType = playerType;
		health = health;
	}
	
	public PUBGPlayer(int playerId, String playerName, String playerType, int health) { //parameterized constructor
		
		this.playerId = playerId;
		this.playerName = playerName;
		this.playerType = playerType;
		this.health = health;
	}
	
	void displayPlayer()
	{
		System.out.println("PlayerID : "+ playerId);
		System.out.println("Player Name :"+ playerName);
		System.out.println("Player Type : "+ playerType);
		System.out.println("Health : "+ health);
	}
}

public class ConstructorDemo {

	public static void main(String[] args) {
		
		PUBGPlayer pg = new PUBGPlayer();  //default constructor
		System.out.println("Guest Player");
		System.out.println("playerID : "+ pg.playerId);
		System.out.println("Player Name :"+ pg.playerName);
		System.out.println("Player Type : "+ pg.playerType);
		System.out.println("Health : "+ pg.health);
		
		System.out.println("--------------------");
		
		PUBGPlayer pg1 = new PUBGPlayer(12, "Sita", "Army", 45);   //parameterized constructor
		System.out.println("Registerd Player");
		pg1.displayPlayer();
	}

}
