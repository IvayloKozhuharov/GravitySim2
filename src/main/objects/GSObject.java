package main.objects;

import java.awt.Graphics;
import java.util.List;

import main.graphics.GraphicsPositionTransformer;

/**
 * This is the parent class of all objects that can appear in the gravity simulation, including playable ones.
 */
public abstract class GSObject {
	
	
	// VARIABLES
	
	private static int ID=0;

	protected boolean debug = false;

	protected final double G = 500.0; // This is just a temporary spot for the gravitational constant.
									  // Maybe I should have it be changeable in some config file.

	
	
	// ABSTRACT METHODS
	
	public abstract double getMass();
	
	public abstract double[] getPos();
	
	public abstract double[] getVel();
	
	/**
	 * This function moves the object forward by 1 physics step.
	 * @return The position of this object.
	 */
	public abstract double[] step();
	
	/**
	 * This function calculates the acceleration due to gravity based on all other physics objects.
	 * @param objs A list of all physics objects in play.
	 * @return A vector representing this acceleration.
	 */
	public abstract double[] accelerateG(List<GSObject> objs);
	
	/**
	 * This sets the variable debug. Currently it makes objects print their own info to the console when their draw function is called.
	 * @param debug True for debug mode, false to turn off debug mode.
	 */
	public void setDebug(boolean debug) {
		this.debug = debug;
	}
	
	/**
	 * The function that allows for the @GSGraphics object to draw any object.
	 * @param g
	 */
	public abstract void draw(Graphics g, GraphicsPositionTransformer gpt);
	
	
	
	// NON-ABSTRACT METHODS
	
	/**
	 * A function that grabs a new ID from the ID variable. The function should be overridden for any non abstract child classes.
	 * @return a new ID.
	 */
	protected int getID() {
		return ID++;
	}
	
//	private static Vector2 commonCenterOfMass = new Vector2();
//	private static double commonMass = 0.0;
//	
//	/**
//	 * Get the common center of mass of all physics objects.
//	 * @return a double array representing the common center of mass.
//	 */
//	public double[] getCCoM() {
//		return commonCenterOfMass.toDoubleArray();
//	}
//	
//	/**
//	 * Get the common mass of all physics objects.
//	 * @return a double representing the total mass.
//	 */
//	public double getCM() {
//		return commonMass;
//	}
//	
//	/**
//	 * Adding a new Object to the common center of mass.
//	 * @param pos position of the object to be added.
//	 * @param mass mass of the object to be added.
//	 */
//	public void add(double[] pos, double mass) {
//		commonCenterOfMass.scalarProduct(commonMass);
//		commonCenterOfMass.add((new Vector2(pos)).scalarProduct(mass));
//		commonMass += mass;
//		commonCenterOfMass.scalarProduct(1/commonMass);
//	}
//	
//	/**
//	 * Remove a object from the common center of mass.
//	 * @param pos position of the object to be removed.
//	 * @param mass mass of object to be removed.
//	 */
//	public void remove(double[] pos, double mass) {
//		commonCenterOfMass.scalarProduct(commonMass);
//		commonCenterOfMass.add((new Vector2(pos)).scalarProduct(mass*(-1)));
//		commonMass -= mass;
//		commonCenterOfMass.scalarProduct(1/commonMass);
//	}
//	
//	/**
//	 * Update the position of an object in the CCoM.
//	 * @param posOld old position
//	 * @param posNew new position
//	 * @param mass mass
//	 */
//	public void update(double[] posOld, double[] posNew, double mass) {
//		commonCenterOfMass.add((new Vector2(posOld)).scalarProduct(mass*(-1)));
//		commonCenterOfMass.add((new Vector2(posNew)).scalarProduct(mass));
//	}
//	
//	/**
//	 * Clears an object out of the CCoM.
//	 */
//	public void delete() {
//		remove(getPos(), getMass());
//	}
	
}
