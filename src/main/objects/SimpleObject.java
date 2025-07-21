package main.objects;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Iterator;
import java.util.List;

import main.datastructures.Vector2;
import main.graphics.GraphicsPositionTransformer;

/**
 * This is the parent object of all gravity simulation objects.
 */
public class SimpleObject extends GSObject{
	
	// PARAMETERS
	// I should have mass, radius(can be replaced with a more precise definition), position, and a velocity vector
	
	private double mass; // This is for any acceleration calculations.
	private double radius; // This is used for the hit-box, and for drawing the object.
	private Vector2 pos;
	private Vector2 vel;
	private Vector2 acc = new Vector2();
//	private double timeStep = 1.0; // Allows for adjustment for lower refresh rates. (Does not work as intended atm)
	private int ID; // Set from a private ID in the super class.
	private Color color = Color.BLACK;
	
	/**
	 * No inital velocity or position constructor
	 * @param mass Mass of this object
	 * @param radius Radius of this object
	 */
	public SimpleObject(double mass, double radius, Vector2 pos) {
		this.mass = mass;
		this.radius = radius;
		this.pos = pos;
		vel = new Vector2();
		ID = super.getID();
	}
	
	/**
	 * Full parameter constructor.
	 * @param mass Mass of this object
	 * @param radius Radius of this object
	 * @param pos a @Vector2 holding this object's position
	 * @param vel a @Vector2 object holding an initial velocity for this object.
	 */
	public SimpleObject(double mass, double radius, Vector2 pos, Vector2 vel) {
		this.mass = mass;
		this.radius = radius;
		this.pos = pos;
		this.vel = vel;
		ID = super.getID();
	}
	
	/**
	 * This is a YAML input friendly version of the constructor for @SimpleObject.
	 * @param mass Mass of this object
	 * @param radius Radius of this object
	 * @param pos a double array holding this object's position
	 * @param vel a double array object holding an initial velocity for this object.
	 */
	public SimpleObject(double mass, double radius, double[] pos, double[] vel) {
		this.mass = mass;
		this.radius = radius;
		this.pos = new Vector2(pos);
		this.vel = new Vector2(vel);
		ID = super.getID();
	}
	
	/**
	 * Moves the object based on its velocity and the effect of other objects.
	 * Currently using Varlet integration, with a calculation for the velocity.
	 * This function is affected by timeStep.
	 * @return a double array representing this object's current position. 
	 */
	public double[] step() {
		pos.add(Vector2.add(Vector2.scalarProduct(vel, timeStep), Vector2.scalarProduct(acc, Math.pow(timeStep, 2)*0.5)));
		vel.add(Vector2.scalarProduct(acc, timeStep));
		return pos.toDoubleArray();
	}
	
	/**
	 * Gives the distance between this and an input object. (uses Pythagorean theorem)
	 * @param obj the object to which the distance will be calculated.
	 * @return The distance between the two objects.
	 */
	public double distance(GSObject obj) {
		Vector2 diff = Vector2.add(pos, (new Vector2(obj.getPos())).scalarProduct(-1));
		return diff.magnitude();
	}
	
	/**
	 * A function that takes a list of all objects on the field and calculates updates
	 * the velocity of this object to match the effect of gravity.
	 * @param objs a @List of all objects that would affect this object.
	 * @return a double array representing this object's velocity after the update.
	 */
	public double[] accelerateG(List<GSObject> objs) {
		Iterator<GSObject> itr = objs.iterator();
		acc.zero();
		while(itr.hasNext()) {
			GSObject temp = itr.next();
			if(temp != this) {
				acc.add(accGrav(temp));
			}
		}
		
		return acc.toDoubleArray();
	}
	
	/**
	 * This function takes a different object and calculates the gravitational acceleration experienced by this object due the input object.
	 * @param obj Object to calculate for.
	 * @return a @Vector2 representing the acceleration experienced (To be added to the current velocity vector).
	 */
	public Vector2 accGrav(GSObject obj) { // Only temporarily public, but I don't see the downside of keeping it so atm.PLZ DONT FORGET!!!
		if(obj == this) {
			return new Vector2(0,0);
		}
		double[] objPos = obj.getPos();
//		System.out.print("-> this: " + this + "-> obj: " + obj);
		Vector2 dir = (new Vector2(objPos[0] - pos.getX(), objPos[1] - pos.getY())).unitVector();
		if(Double.isNaN(dir.getX())) {
			dir.setX(0);
		}
		if(Double.isNaN(dir.getY())) {
			dir.setY(0);
		}
//		System.out.println("-> Vector dir: " + dir);
//		System.out.println("-> distance: " + this.distance(obj) + "\n");
		
		double magnitude = G * obj.getMass() / Math.pow(this.distance(obj), 2);
		return dir.scalarProduct((magnitude));
	}
	
	/**
	 * Allows for the direct addition to the acceleration vector.
	 * The intent of this function is to be used by child classes for specific behaviors.
	 * @param addAcc A double array of acceleration to be added.
	 * @return A double array representing the updated acceleration.
	 */
	protected double[] addAcc(double[] addAcc) {
		acc.add(addAcc);
		
		return acc.toDoubleArray();
	}
		
	@Override
	public double getMass() {
		return mass;
	}
	
	public double getRadius() {
		return radius;
	}

	@Override
	public double[] getPos() {
		return pos.toDoubleArray();
	}

	@Override
	public double[] getVel() {
		return vel.toDoubleArray();
	}
	
	public double[] getAcc() {
		return acc.toDoubleArray();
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
	
//	public double getTimeStep() {
//		return timeStep;
//	}
	
	public Color getColor() {
		return color;
	}
	
	protected void setMass(double mass) {
		this.mass = mass;
		if(Double.isNaN(mass)) {
			mass = 0;
		}
	}
	
	protected void setVel(double[] nVel) {
		if(nVel == null) {
			return;
		}
		vel = new Vector2(nVel);
	}
	
	public void setRadius(double radius) {
		this.radius = radius;
	}
	
//	public void setTimeStep(double timeStep) {
//		if(timeStep == 0.0) {
//			throw new ArithmeticException("Cannot have a time step of 0!");
//		}
//		this.timeStep = timeStep;
//	}
	
	public void setColor(Color nColor) {
		color = nColor;
	}
	
	@Override
	public int getID() {
		return ID;
	}

	@Override
	public void draw(Graphics g, GraphicsPositionTransformer gpt) {
		if(debug) {
			System.out.println(this);
		}

		g.setColor(color);
		
		double[] screenPos = gpt.transform(getPos());
		double scale = gpt.getScale();
		
		g.drawOval((int)(screenPos[0]-radius*scale), (int)(screenPos[1]-radius*scale), (int)(2*radius*scale), (int)(2*radius*scale));
	}
	
//	public void delete() {
//		super.remove(getPos(), mass);
//	}
	
}
