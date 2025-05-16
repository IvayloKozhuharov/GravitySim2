package main.objects;

import java.awt.Color;
import java.awt.Graphics;
import java.util.List;

import main.datastructures.Vector2;
import main.graphics.GraphicsPositionTransformer;

/**
 * This is a specialized @GSObject sub-class that should only be used by @GraphicsPositionTransformer .
 * The point of this class is to allow for the camera to follow other objects or the common center of mass.
 */
public class CameraTargeter extends PinnedObject{
	
	private int cameraMode;
	private List<GSObject> objs;
	private int target;

	public CameraTargeter(Vector2 pos, boolean visible, int mode, List<GSObject> objs) {
		super(0, 20, pos, visible);
		super.setColor(Color.WHITE);
		cameraMode = mode;
		this.objs = objs;
		target = 0;
	}
	
	public boolean setMode(int newMode) {
		
		if(newMode < 0 || newMode > 10) {
			return false;
		}
		
		cameraMode = newMode;
		return true;
		
	}
	
	@Override
	public double[] step() {
		
//		System.out.println("The current camera mode is: " + cameraMode);
		
		switch (cameraMode) {
			
		case 1:
			// TODO: Follow Target
			super.setPos(objs.get(target).getPos());
			break;
		
		case 2:
			// TODO: Follow Common center of mass
			Vector2 CCoM = new Vector2();
			double totalMass = 0;
			for(GSObject temp : objs) {
				CCoM.add( Vector2.scalarProduct(temp.getPos(), temp.getMass()) );
				totalMass += temp.getMass();
			}
			CCoM.scalarProduct(1/totalMass);
			super.setPos(CCoM.toDoubleArray());
			break;
			
		case 3:
			// TODO: Move Up
			double[] tempVel1 = {0.0, -8.0};
			super.setVel(tempVel1);
			break;
			
		case 4:
			// TODO: Move Right
			double[] tempVel2 = {8.0, 0.0};
			super.setVel(tempVel2);
			break;
			
		case 5:
			// TODO: Move Down
			double[] tempVel3 = {0.0, 8.0};
			super.setVel(tempVel3);
			break;
			
		case 6:
			// TODO: Move Left
			double[] tempVel4 = {-8.0, 0.0};
			super.setVel(tempVel4);
			break;
			
		case 7:
			// TODO: Move Up-Right
			double[] tempVel5 = {8.0/Math.sqrt(2), -8.0/Math.sqrt(2)};
			super.setVel(tempVel5);
			break;
			
		case 8:
			// TODO: Move Right-Down
			double[] tempVel6 = {8.0/Math.sqrt(2), 8.0/Math.sqrt(2)};
			super.setVel(tempVel6);
			break;
			
		case 9:
			// TODO: Move Down-Left
			double[] tempVel7 = {-8.0/Math.sqrt(2), 8.0/Math.sqrt(2)};
			super.setVel(tempVel7);
			break;
			
		case 10:
			// TODO: Move Left-Up
			double[] tempVel8 = {-8.0/Math.sqrt(2), -8.0/Math.sqrt(2)};
			super.setVel(tempVel8);
			break;
			
		default:
			double[] vel = {0, 0};
			super.setVel(vel);
		}
		
		return super.getPos();
		
	}
	
	@Override
	public void draw(Graphics g, GraphicsPositionTransformer gpt) {
		if(debug) {
			System.out.println(this);
		}
		
		return;
		
//		g.setColor(super.getColor());
//		g.drawLine((int) (super.getPos()[0]-super.getRadius()), (int) (super.getPos()[1]), (int) (super.getPos()[0]+super.getRadius()), (int) (super.getPos()[1]));
//		g.drawLine((int) (super.getPos()[0]), (int) (super.getPos()[1]-super.getRadius()), (int) (super.getPos()[0]), (int) (super.getPos()[1]+super.getRadius()));
	}

}
