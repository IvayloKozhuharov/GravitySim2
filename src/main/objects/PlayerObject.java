package main.objects;

import main.datastructures.Vector2;

public class PlayerObject extends SimpleObject{
	
	
	// VARIABLES
	
	private double theta;
	private double thrust;
	private double thetaDelta;
	
	public PlayerObject(double mass, double radius, Vector2 pos, Vector2 vel) {
		super(mass, radius, pos, vel);
		// TODO Auto-generated constructor stub
	}

}
