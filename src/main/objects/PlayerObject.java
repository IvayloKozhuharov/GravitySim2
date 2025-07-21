package main.objects;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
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
	private boolean[] turnInput = {false, false}; // Turning control bits
	private double thrust;
	private boolean thrusting = false; // Thrust control bit
	private boolean massGenerating = false; // Mass generator control bit
	private double massGenScale = 10; // How much to multiply the mass of the object by when using mass generation.
	
	private KeyStroke[] keys = {KeyStroke.getKeyStroke("W"), KeyStroke.getKeyStroke("released W"),
								KeyStroke.getKeyStroke("A"), KeyStroke.getKeyStroke("released A"),
								KeyStroke.getKeyStroke("D"), KeyStroke.getKeyStroke("released D"),
								KeyStroke.getKeyStroke("SPACE"), KeyStroke.getKeyStroke("released SPACE") };
	
	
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
//		g.drawOval((int)(screenPos[0]-super.getRadius()*scale), (int)(screenPos[1]-super.getRadius()*scale), (int)(2*super.getRadius()*scale), (int)(2*super.getRadius()*scale));
		
		//Flame
		
		if(thrusting) {
			g.setColor(Color.PINK);
			
			int[] xt = new int[3];
			int[] yt = new int[3];
			
			temp = Vector2.polarVec(theta+(3*Math.PI/4), super.getRadius()*scale*0.6);
			xt[0] = (int) (temp.getX()+screenPos[0]);
			yt[0] = (int) (temp.getY()+screenPos[1]);
			temp = Vector2.polarVec(theta+(5*Math.PI/4), super.getRadius()*scale*0.6);
			xt[1] = (int) (temp.getX()+screenPos[0]);
			yt[1] = (int) (temp.getY()+screenPos[1]);
			temp = Vector2.polarVec(theta+Math.PI, super.getRadius()*scale*1.4);
			xt[2] = (int) (temp.getX()+screenPos[0]);
			yt[2] = (int) (temp.getY()+screenPos[1]);
			
			g.drawPolygon(xt, yt, 3);
			
		}
		
	}
	
	public double getMassGenScl() {
		return massGenScale;
	}
	
	public void setMassGenScl(double massGenScale) {
		this.massGenScale = massGenScale;
	}
	
	/**
	 * This function takes the key list (currently hard-coded into the class, but will soon be taken from a config file) and assigns
	 * key bingdings and actions to each of these keys.
	 * @param graphics The graphics window to which to assign the key bindings.
	 */
	public void registerControls(GSGraphics graphics) {
		
		AbstractAction thrustStart = new AbstractAction() { // W or applying acceleration forward.
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
				thrusting = true;
				
			}
		};
		
		AbstractAction thrustStop = new AbstractAction() { // W released or stop applying acceleration forward.
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				thrusting = false;
				
			}
		};
		
		AbstractAction turnLeft = new AbstractAction() { // A or turn left at turnRate.
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[1] = true;
				
			}
		};
		
		AbstractAction turnLeftStop = new AbstractAction() { // A released or stop turning left.
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[1] = false;
				
			}
		};
		
		AbstractAction turnRight = new AbstractAction() { // D or turn right at turnRate.
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[0] = true;
				
			}
		};
		
		AbstractAction turnRightStop = new AbstractAction() { // D released or stop turning right.
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[0] = false;
				
			}
		};
		
		AbstractAction massGenerate = new AbstractAction() { // SPACE or generate mass while respecting conservation of momentum.
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
				if(!massGenerating) {
					Vector2 tempV = new Vector2(getVel());
					tempV.scalarProduct(1/massGenScale);
					setVel(tempV.toDoubleArray());
					setMass(getMass()*massGenScale);
					thrust = thrust / massGenScale;
					massGenerating = true;
				}
				
			}
		};
		
		AbstractAction massShed = new AbstractAction() { // SPACE released or return to regular mass while following conservation of momentum.
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
				if(massGenerating) {
					Vector2 tempV = new Vector2(getVel());
					tempV.scalarProduct(massGenScale);
					setVel(tempV.toDoubleArray());
					setMass(getMass()/massGenScale);
					thrust = thrust * massGenScale;
					massGenerating = false;
				}
				
			}
		};
		
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[0], "thrustStart");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[1], "thrustStop");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[2], "turnLeft");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[3], "turnLeftStop");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[4], "turnRight");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[5], "turnRightStop");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[6], "massGenerate");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(keys[7], "massShed");
		
		graphics.getActionMap().put("thrustStart", thrustStart);
		graphics.getActionMap().put("thrustStop", thrustStop);
		graphics.getActionMap().put("turnLeft", turnLeft);
		graphics.getActionMap().put("turnLeftStop", turnLeftStop);
		graphics.getActionMap().put("turnRight", turnRight);
		graphics.getActionMap().put("turnRightStop", turnRightStop);
		graphics.getActionMap().put("massGenerate", massGenerate);
		graphics.getActionMap().put("massShed", massShed);
		
	}
	
}
