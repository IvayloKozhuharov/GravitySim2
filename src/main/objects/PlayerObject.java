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
	private boolean[] turnInput = {false, false};
	private double thrust;
	private boolean thrusting = false;
	private boolean massGenerating = false;
	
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
	
	public void registerControls(GSGraphics graphics) {
		
		AbstractAction thrustStart = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
				thrusting = true;
				
			}
		};
		
		AbstractAction thrustStop = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				thrusting = false;
				
			}
		};
		
		AbstractAction turnLeft = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[1] = true;
				
			}
		};
		
		AbstractAction turnLeftStop = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[1] = false;
				
			}
		};
		
		AbstractAction turnRight = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[0] = true;
				
			}
		};
		
		AbstractAction turnRightStop = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				turnInput[0] = false;
				
			}
		};
		
		AbstractAction massGenerate = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
				if(!massGenerating) {
					Vector2 tempV = new Vector2(getVel());
					tempV.scalarProduct(0.1);
					setVel(tempV.toDoubleArray());
					setMass(getMass()*10);
					thrust = thrust / 10;
					massGenerating = true;
				}
				
			}
		};
		
		AbstractAction massShed = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
				if(massGenerating) {
					Vector2 tempV = new Vector2(getVel());
					tempV.scalarProduct(10);
					setVel(tempV.toDoubleArray());
					setMass(getMass()/10);
					thrust = thrust * 10;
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
