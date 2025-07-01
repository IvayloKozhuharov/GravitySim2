package main.objects;

import java.awt.Graphics;
import java.util.List;

import javax.swing.KeyStroke;

import main.datastructures.Vector2;
import main.graphics.GSGraphics;
import main.graphics.GraphicsPositionTransformer;

/**
 * This is a basic form of a player class. This object has a direction, can turn, and can accelerate in that direction.
 */
public class PlayerObject extends SimpleObject{
	
	
	// VARIABLES
	
	private double theta;
//	Potential Varlet integration implementation of turning. It may be too much computation, so I will leave it unimplemented for now.
//	private double thetaV;
//	private double thetaA;
	private double turnRate;
	private boolean[] turnInput = {false, false};
	
	private double thrust;
	private boolean thrusting = false;
	
	private KeyStroke[] keys = {KeyStroke.getKeyStroke('w')};
	
	
	
	// CONSTRUCTORS
	
	public PlayerObject(double mass, double radius, Vector2 pos, Vector2 vel, double theta, double thrust, double turnRate) {
		super(mass, radius, pos, vel);
		this.theta = theta;
		this.thrust = thrust;
		this.turnRate = turnRate;
	}
	
	@Override
	public double[] step() {
		if(turnInput[0]&&!turnInput[1]) {
			theta = theta + super.getTimeStep()*turnRate;
		}
		if(!turnInput[0]&&turnInput[1]) {
			theta = theta - super.getTimeStep()*turnRate;
		}
		
		return super.step();
	}
	
	@Override
	public double[] accelerateG(List<GSObject> objs) {
		super.accelerateG(objs);
		if(thrusting) {
			super.addAcc(Vector2.polarVec(theta, thrust).toDoubleArray());
		}
		return super.getAcc();
	}
	
	@Override
	public void draw(Graphics g, GraphicsPositionTransformer gpt) {
		if(debug) {
			System.out.println(this);
		}

		g.setColor(super.getColor());
		
		double[] screenPos = gpt.transform(getPos());
		double scale = gpt.getScale();
		
		int[] x = new int[4];
		int[] y = new int[4];
		
		Vector2 temp = Vector2.polarVec(theta, super.getRadius()*scale);
		x[0] = (int) (temp.getX()+screenPos[0]);
		y[0] = (int) (temp.getY()+screenPos[1]);
		temp = Vector2.polarVec(theta+(3*Math.PI/4), super.getRadius()*scale);
		x[1] = (int) (temp.getX()+screenPos[0]);
		y[1] = (int) (temp.getY()+screenPos[1]);
		temp = Vector2.polarVec(theta+(Math.PI), super.getRadius()*scale*0.3);
		x[2] = (int) (temp.getX()+screenPos[0]);
		y[2] = (int) (temp.getY()+screenPos[1]);
		temp = Vector2.polarVec(theta+(5*Math.PI/4), super.getRadius()*scale);
		x[3] = (int) (temp.getX()+screenPos[0]);
		y[3] = (int) (temp.getY()+screenPos[1]);
		
		g.drawPolygon(x, y, 4);
		g.drawOval((int)(screenPos[0]-super.getRadius()*scale), (int)(screenPos[1]-super.getRadius()*scale), (int)(2*super.getRadius()*scale), (int)(2*super.getRadius()*scale));
	}
	
	public void registerControls(GSGraphics graphics) {
		
	}
	
}
