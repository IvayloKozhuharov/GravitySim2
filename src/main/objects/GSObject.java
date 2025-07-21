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
	
	protected double timeStep = 1.0;

	
	
	// ABSTRACT METHODS
	
	public abstract double getMass();
	
	public abstract double[] getPos();
	
	public abstract double[] getVel();
	
	public double getTimeStep() {
		return timeStep;
	}
	
	public void setTimeStep(double timeStep) {
		if(timeStep == 0.0) {
			throw new ArithmeticException("Cannot have a time step of 0!");
		}
		this.timeStep = timeStep;
	}
	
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
	
}
