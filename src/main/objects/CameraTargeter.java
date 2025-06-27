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
	
	public int getMode() {
		return cameraMode;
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
			// TODO: Move Right // 3
			double[] tempVel2 = {2.0, 0.0};
			super.setVel(tempVel2);
			super.step();
			break;
			
		case 4:
			// TODO: Move Right-Down // 4
			double[] tempVel6 = {2.0/Math.sqrt(2), 2.0/Math.sqrt(2)};
			super.setVel(tempVel6);
			super.step();
			break;
			
		case 5:
			// TODO: Move Down // 5
			double[] tempVel3 = {0.0, 2.0};
			super.setVel(tempVel3);
			super.step();
			break;
			
		case 6:
			// TODO: Move Down-Left // 6
			double[] tempVel7 = {-2.0/Math.sqrt(2), 2.0/Math.sqrt(2)};
			super.setVel(tempVel7);
			super.step();
			break;
			
		case 7:
			// TODO: Move Left // 7
			double[] tempVel4 = {-2.0, 0.0};
			super.setVel(tempVel4);
			super.step();
			break;
			
		case 8:
			// TODO: Move Left-Up // 8
			double[] tempVel8 = {-2.0/Math.sqrt(2), -2.0/Math.sqrt(2)};
			super.setVel(tempVel8);
			super.step();
			break;
			
		case 9:
			// TODO: Move Up // 9
			double[] tempVel1 = {0.0, -2.0};
			super.setVel(tempVel1);
			super.step();
			break;
			
		case 10:
			// TODO: Move Up-Right // 10
			double[] tempVel5 = {2.0/Math.sqrt(2), -2.0/Math.sqrt(2)};
			super.setVel(tempVel5);
			super.step();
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
			System.out.println("Current Mode is: " + cameraMode);
		}
		
		return;
		
	}
	
	public int getTarget() {
		return target;
	}
	
	public boolean setTarget(int target) {
		if(target < 0 || target > objs.size()-1) {
			return false;
		}
		
		this.target = target;
		
		return true;
	}

}
