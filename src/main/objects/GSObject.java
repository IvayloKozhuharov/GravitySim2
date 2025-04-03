package main.objects;

/**
 * This is the parent class of all objects that can appear in the gravity simulation, including playable ones.
 */
public abstract class GSObject {
	
	private static int ID=0;
	
	public abstract double getMass();
	
	public abstract double[] getPos();
	
	public abstract double[] getVel();
	
	public abstract double[] step();
	
	public int getID() {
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
