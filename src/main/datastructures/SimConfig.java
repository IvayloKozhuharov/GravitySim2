package main.datastructures;

public class SimConfig {
	
	private double timeStep; // Time that has passed between physics updates
	private int gWidth; // Preferred width for the graphics window.
	private int gHeight; // Preferred height for the graphics widow.
	private int dT; // Time between physics updates
	private int ref; // Physics updates between graphics updates
	
	public SimConfig(double timeStep, int gWidth, int gHeight, int dT, int ref) {
		this.timeStep = timeStep;
		this.gWidth = gWidth;
		this.gHeight = gHeight;
		this.dT = dT;
		this.ref = ref;
	}
	
	public double getTimeStep() {
		return timeStep;
	}
	
	public int getWidth() {
		return gWidth;
	}
	
	public int getHeight() {
		return gHeight;
	}
	
	public int getDT() {
		return dT;
	}
	
	public int getRef() {
		return ref;
	}
	
	public void setTimeStep(double timeStep) {
		this.timeStep = timeStep;
	}
	
	public void setWidth(int gWidth) {
		this.gWidth = gWidth;
	}
	
	public void setHeight(int gHeight) {
		this.gHeight = gHeight;
	}
	
	public void setDT(int dT) {
		this.dT = dT;
	}
	
	public void setRef(int ref) {
		this.ref = ref;
	}
	
}
