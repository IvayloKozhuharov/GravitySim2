package main.objects;

import java.awt.Color;
import java.awt.Graphics;
import java.util.List;

import main.datastructures.Vector2;
import main.graphics.GraphicsPositionTransformer;

/**
 * This is a @GSObject that is not affected by other objects' gravitational fields. It is intended for specialized roles.
 */
public class PinnedObject extends GSObject{
	
	private double mass; // This is for any acceleration calculations.
	private double radius; // This is used for the hit-box, and for drawing the object.
	private Vector2 pos;
	private int ID; // Set from a private ID in the super class.
	private Color color = Color.BLACK;
	private double timeStep = 1.0;
	private boolean visible;
	
	private Vector2 vel;

	public PinnedObject(double mass, double radius, Vector2 pos, boolean visible) {
		ID = super.getID();
		this.mass = mass;
		this.radius = radius;
		this.pos = pos;
		vel = new Vector2();
		this.visible = visible;
	}
	
	@Override
	public double[] step() {
		pos.add(Vector2.scalarProduct(vel, timeStep));
		return pos.toDoubleArray();
	}
	
	@Override
	public double getMass() {
		return mass;
	}

	@Override
	public double[] getPos() {
		return pos.toDoubleArray();
	}

	@Override
	public double[] getVel() {
		return vel.toDoubleArray();
	}
	
	public Color getColor() {
		return color;
	}
	
	public double getRadius() {
		return radius;
	}
	
	public double getTimeStep() {
		return timeStep;
	}

	@Override
	public double[] accelerateG(List<GSObject> objs) {
		double[] acc = {0.0, 0.0};
		return acc;
	}

	@Override
	public void draw(Graphics g, GraphicsPositionTransformer gpt) {
		if(debug) {
			System.out.println(this);
		}
		
		if(!visible) {
			return;
		}
		
		g.setColor(color);
		
		double[] screenPos = gpt.transform(getPos());
		
		g.drawOval((int)(screenPos[0]-radius), (int)(screenPos[1]-radius), (int)(2*radius), (int)(2*radius));
		g.fillOval((int)(screenPos[0]-(radius/2)), (int)(screenPos[1]-(radius/2)), (int)(radius), (int)(radius));
	
	}
	
	public void setColor(Color color) {
		this.color = color;
	}
	
	public void setTimeStep(double timeStep) {
		if(timeStep == 0.0) {
			throw new ArithmeticException("Cannot have a time step of 0!");
		}
		this.timeStep = timeStep;
	}
	
	public void setVisible(boolean vis) {
		visible = vis;
	}
	
	
	// MOVEMENT COMMANDS
	
	/**
	 * Sets the position of the object.
	 * @param nPos A double array representing the position to go to.
	 */
	public void setPos(double[] nPos) {
		pos.setX(nPos[0]);
		pos.setY(nPos[1]);
		vel.zero();
	}
	
	/**
	 * Sets the velocity of the object.
	 * @param nVel A double array representing the velocity of the object.
	 */
	public void setVel(double[] nVel) {
		vel.setX(nVel[0]);
		vel.setY(nVel[1]);
	}
	
	@Override
	public String toString() {
		StringBuilder str = new StringBuilder();
		str.append("Object #");
		str.append(ID);
		str.append(":\nMass = ");
		str.append(mass);
		str.append("\nRadius = ");
		str.append(radius);
		str.append("\nPosition = ");
		str.append(pos);
		str.append("\nVelocity = ");
		str.append(vel);
		str.append("\n");
		
		return str.toString();
	}
	
	@Override
	public int getID() {
		return ID;
	}
	
}
