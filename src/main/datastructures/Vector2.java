package main.datastructures;

import java.text.DecimalFormat;

//Author: Ivaylo D Kozhuharov

/**
 * This class is meant to be a 2D vector similar to vector3 in C#(I think). There is also a vector class in Java, but I haven't looked at it.
 */
public class Vector2 implements Comparable<Vector2>{
	
	
	
	// VARIABLES
	
	private double x;
	private double y;
	
	
	
	// CONSTANTS
	
	public static final double[] i = {1, 0};
	public static final double[] j = {0, 1};
	
	
	
	// CONSTRUCTORS
	
	public Vector2() {
		x=0;
		y=0;
	}
	
	public Vector2(double x, double y) {
		this.x = x;
		this.y = y;
		NaNCheck();
	}
	
	public Vector2(double[] vec) {
		x = vec[0];
		y = vec[1];
		NaNCheck();
	}
	
	/**
	 * A function that creates a vector from polar coordinates.
	 * This is a function because @Vector2 already had a (double, double) constructor.
	 * @param theta angle of vector
	 * @param r magnitude of vector
	 * @return A @Vector2 object with given dimensions.
	 */
	public static Vector2 polarVec(double theta, double r) {
		double x = Math.cos(theta)*r; 
		double y = Math.sin(theta)*r;
		return new Vector2(x, y);
	}
	
	
	
	// UTILITY METHODS
	
	/**
	 * A function that checks if either of the component vectors are NaN and changes them to 0.
	 * This is an internal function that is used by other methods to ensure NaNs aren't stored in the vector.
	 */
	private void NaNCheck() {
		if(Double.isNaN(x)) {
			x = 0;
		}
		if(Double.isNaN(y))	{
			y = 0;
		}
	}
	
	
	
	// VECTOR PROPERTIES
	
	public double getX() {
		return x;
	}
	
	public double getY() {
		return y;
	}
	
	/**
	 * Gives you the magnitude of this vector.
	 * @return A double representing this vector's magnitude
	 */
	public double magnitude() {
		return Math.sqrt(Math.pow(x,2) + Math.pow(y, 2));
	}
	
	/**
	 * Gives you the quadrant of this vector.
	 * @return Returns 0 if < 0, 0 >, 1 for < >0, >=0 >, 2 for < <=0, >0 >, 3 for < <0, <=0 >, 4 for < >=0, >0 >
	 */
	public int quadrant() {
		if(x == 0 && y == 0) {
			return 0;
		}
		if(x > 0 && y >= 0) {
			return 1;
		}
		if(x <= 0 && y > 0) {
			return 2;
		}
		if(x < 0 && y <= 0) {
			return 3;
		}
		return 4;
	}
	
	/**
	 * Gives the angle at which this vector is pointing, with 0 being the positive x-axis.
	 * @return A double in the range [0, 2pi). 
	 */
	public double theta() {
		int quadrant = this.quadrant();
		if(quadrant == 0) {
			return 0.0;
		}
		if(x == 0) {
			if(y > 0) {
				return Math.PI/2;
			}
			else {
				return Math.PI*3/2;
			}
		}
		double thetaTan = Math.atan(y/x);
		if(quadrant == 2 || quadrant == 3) {
			return thetaTan + Math.PI;
		}
		if(quadrant == 4) {
			return (2 * Math.PI) + thetaTan;
		}
		return thetaTan;
	}
	
	
	
	// VECTOR OPERATIONS
	
	public void setX(double x) {
		this.x = x;
		NaNCheck();
	}
	
	public void setY(double y) {
		this.y = y;
		NaNCheck();
	}
	
	/**
	 * Sets the x and y values of the vector to 0.
	 */
	public void zero() {
		x = 0;
		y = 0;
	}
	
	/**
	 * Adds this vector and the one that is passed in. The addition only affects this vector and not the one that is passed in.
	 * @param vec2 Vector to be added.
	 * @return Returns a self reference.
	 */
	public Vector2 add(Vector2 vec2) {
		
		if(vec2 != null) {
			x += vec2.getX();
			y += vec2.getY();
		}
		
		NaNCheck();

		return this;
	}
	
	/**
	 * This is an overloaded version of the regular add function that takes a single @Vector2. The purpose of this function is to
	 * cut down on unnecessary creations of new @Vector2 objects.
	 * @param vec2 a double array representing a 2D vector.
	 * @return Returns a self reference.
	 */
	public Vector2 add(double[] vec2) {
		
		if(vec2 != null) {
			x += vec2[0];
			y += vec2[1];
		}
		
		NaNCheck();

		return this;
	}
	
	/**
	 * Adds two vectors together and returns a new vector.
	 * @param vec1 first vector
	 * @param vec2 second vector
	 * @return A new vector with representing the sum of the two inputs.
	 */
	public static Vector2 add(Vector2 vec1, Vector2 vec2) {
		double x = vec1.getX() + vec2.getX();
		double y = vec1.getY() + vec2.getY();
		return new Vector2(x, y);
	}

	/**
	 * Adds two vectors together and returns a new vector.
	 * @param vec1 first vector
	 * @param vec2 second vector
	 * @return A new vector with representing the sum of the two inputs.
	 */
	public static Vector2 add(Vector2 vec1, double[] vec2) {
		double x = vec1.getX() + vec2[0];
		double y = vec1.getY() + vec2[1];
		return new Vector2(x, y);
	}

	/**
	 * Adds two vectors together and returns a new vector.
	 * @param vec1 first vector
	 * @param vec2 second vector
	 * @return A new vector with representing the sum of the two inputs.
	 */
	public static Vector2 add(double[] vec1, Vector2 vec2) {
		double x = vec1[0] + vec2.getX();
		double y = vec1[1] + vec2.getY();
		return new Vector2(x, y);
	}
	
	/**
	 * Adds two vectors together and returns a new vector.
	 * @param vec1 first vector
	 * @param vec2 second vector
	 * @return A new vector with representing the sum of the two inputs.
	 */
	public static Vector2 add(double[] vec1, double[] vec2) {
		double x = vec1[0] + vec2[0];
		double y = vec1[1] + vec2[1];
		return new Vector2(x, y);
	}

	
	/**
	 * Scales this vector by the amount specified.
	 * @param scale the scalar to be applied.
	 * @return A self reference.
	 */
	public Vector2 scalarProduct(double scale) {
		x *= scale;
		y *= scale;
		
		NaNCheck();
		
		return this;
	}
	
	/**
	 * A static variant of the scalarProduct function that creates a new vector that has been scaled.
	 * @param vec vector to be scaled
	 * @param scale the scalar to be applied
	 * @return A new vector representing the a scaled version of the original vector.
	 */
	public static Vector2 scalarProduct(Vector2 vec, double scale) {
		return new Vector2(vec.getX() * scale, vec.getY() * scale);
	}

	/**
	 * A static variant of the scalarProduct function that creates a new vector that has been scaled.
	 * @param vec vector to be scaled
	 * @param scale the scalar to be applied
	 * @return A new vector representing the a scaled version of the original vector.
	 */
	public static Vector2 scalarProduct(double[] vec, double scale) {
		return new Vector2(vec[0] * scale, vec[1] * scale);
	}
	
	/**
	 * This function gives the dot product between this vector2 and another that is passed in.
	 * The dot product gives you a measure of how closely aligned two vectors are.
	 * @param vec2 The second vector for the dot product.
	 * @return A double representing the dot product.
	 */
	public double dotProduct(Vector2 vec2) {
		double angleDiff = Math.abs(this.theta()-vec2.theta());
		if(angleDiff > Math.PI) {
			angleDiff = 2*Math.PI - angleDiff;
		}
		return Math.cos(angleDiff)*this.magnitude()*vec2.magnitude();
	}
	
	/**
	 * Makes the current vector a unit vector.
	 * @return A self reference.
	 */
	public Vector2 unitVector() {
		if(x == 0 && y == 0) {
			return this;
		}
		double mag = this.magnitude();
		x /= mag;
		y /= mag;

		NaNCheck();

		return this;
	}

	@Override
	public int compareTo(Vector2 arg0) {
		if(this.magnitude() == arg0.magnitude()) {
			return 0;
		}
		if(this.magnitude() > arg0.magnitude()) {
			return (int) (1 + this.magnitude()-arg0.magnitude());
		}
		return -1 * (int) (1 + arg0.magnitude()-this.magnitude());
	}
	
	
	
	// OUTPUT FUNCTIONS
	
	/**
	 * Returns the values of this vectors as a double array.
	 * @return a 2 element array in the format [x, y].
	 */
	public double[] toDoubleArray() {
		double[] output = {x, y};
		return output;
	}
	
	@Override
	public String toString() {
		DecimalFormat tempFormat = new DecimalFormat("#.00");
		return "<" + tempFormat.format(x) + ", " + tempFormat.format(y) + ">";
//		return "<" + x + ", " + y + ">";
	}
	
	/**
	 * Makes a copy of this vector
	 * @return a new @Vector2
	 */
	public Vector2 copy() {
		return new Vector2(x, y);
	}
	
	@Override
	public boolean equals(Object obj) {
		if(obj.getClass() != Vector2.class) {
			return false;
		}
		Vector2 temp = (Vector2) obj;
		if(x == temp.getX() && y == temp.getY()) {
			return true;
		}
		return false;
	}
	
}
