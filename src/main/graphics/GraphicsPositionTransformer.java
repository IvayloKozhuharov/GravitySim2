package main.graphics;

import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.KeyStroke;

import main.datastructures.Vector2;
import main.objects.CameraTargeter;
import main.objects.GSObject;

/**
 * This class helps transform the real position coordinates to on screen positions.
 */
public class GraphicsPositionTransformer {
	
	
	private double scale;
	private CameraTargeter cam1; // Stores the offset for the camera.
	private List<GSObject> objs;
	private GSGraphics graphics;
	
	// CONTROL VARIABLES
	int mode = 0; // 0 is for stationary camera / 1 is for follow target / 2 is for follow common center of mass.
	boolean keyControl = false; // May be vestigial.
	boolean[] directionKeys = {false, false, false, false}; // Up, Right, Down, Left | Could do binary storage instead if speed is required.
	
	public GraphicsPositionTransformer(List<GSObject> objsIn, GSGraphics graphics) {
		scale = 1;
		objs = objsIn;
		this.graphics = graphics;
		cam1 = new CameraTargeter(new Vector2(graphics.getFrame().getWidth()/2, graphics.getFrame().getHeight()/2), false, 0, objs);
//		cam1.setDebug(true);
		objs.add(cam1);
		keySetup();
	}
	
	public GraphicsPositionTransformer(List<GSObject> objsIn, GSGraphics graphics, double scale, Vector2 shift) {
		this.scale = scale;
		objs = objsIn;
		this.graphics = graphics;
		cam1 = new CameraTargeter(Vector2.add(shift, new Vector2(graphics.getFrame().getWidth()/2, graphics.getFrame().getHeight()/2)), false, 0, objs);
//		cam1.setDebug(true);
		objs.add(cam1);
		keySetup();
	}
	
	/**
	 * This is an internal function that sets up the key bindings.
	 * This functionality should eventually be able to take key assignments from a key-bindings file.
	 */
	private void keySetup() {

		AbstractAction modePlus = new AbstractAction() {

			@Override
			public void actionPerformed(ActionEvent arg0) {
				
//				System.out.println("The button ] was pressed!");
				
				mode++;
				if(mode>2) {
					mode = 0;
				}
				
				cam1.setMode(mode);
				
			}
			
		};

		AbstractAction modeMinus = new AbstractAction() {

			@Override
			public void actionPerformed(ActionEvent arg0) {
				
//				System.out.println("The button [ was pressed!");
				
				mode--;
				if(mode<0) {
					mode = 2;
				}
				
				cam1.setMode(mode);
				
			}
			
		};
		
		AbstractAction targetPlus = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
//				System.out.println("The button > was pressed!");
				
				int targetCam = cam1.getTarget();
				if(targetCam >= objs.size()-2) {
					cam1.setTarget(0);
				}
				
				else {
					cam1.setTarget(targetCam+1);
				}
				
			}
		};
		
		AbstractAction targetMinus = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
//				System.out.println("The button < was pressed!");
				
				int targetCam = cam1.getTarget();
				if(targetCam <= 0) {
					cam1.setTarget(objs.size()-2);
				}
				
				else {
					cam1.setTarget(targetCam-1);
				}
				
			}
		};
		
		AbstractAction zoomIn = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
//				System.out.println("The button + was pressed!");
				
				addScale(0.1);
				
			}
		};
		
		AbstractAction zoomOut = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
//				System.out.println("The button - was pressed!");
				
				if(getScale() <= 0.1) {
					return;
				}
				
				addScale(-0.1);
				
			}
		};
		
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(']'), "modePlus");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('['), "modeMinus");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('.'), "targetPlus");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(','), "targetMinus");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('='), "zoomIn");
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke('-'), "zoomOut");
		
		graphics.getActionMap().put("modePlus", modePlus);
		graphics.getActionMap().put("modeMinus", modeMinus);
		graphics.getActionMap().put("targetPlus", targetPlus);
		graphics.getActionMap().put("targetMinus", targetMinus);
		graphics.getActionMap().put("zoomIn", zoomIn);
		graphics.getActionMap().put("zoomOut", zoomOut);
		
		directionKeyPress(KeyStroke.getKeyStroke("UP"), "up", true, 0);
		directionKeyPress(KeyStroke.getKeyStroke("released UP"), "upR", false, 0);
		
		directionKeyPress(KeyStroke.getKeyStroke("RIGHT"), "right", true, 1);
		directionKeyPress(KeyStroke.getKeyStroke("released RIGHT"), "rightR", false, 1);
		
		directionKeyPress(KeyStroke.getKeyStroke("DOWN"), "down", true, 2);
		directionKeyPress(KeyStroke.getKeyStroke("released DOWN"), "downR", false, 2);
		
		directionKeyPress(KeyStroke.getKeyStroke("LEFT"), "left", true, 3);
		directionKeyPress(KeyStroke.getKeyStroke("released LEFT"), "leftR", false, 3);
		
//		KeyStroke[] keys = graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).allKeys();
//		for(KeyStroke key : keys) {
//			System.out.println("Key: " + key);
//			System.out.println("Action: " + graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).get(key));
//			graphics.getActionMap().get(graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).get(key)).actionPerformed(null);
//		}

	}
	
	/**
	 * This is another internal function that helps make direction key assignments less bulky 
	 * and sets the velocity of the @CameraTargeter.
	 */
	private void directionKeyPress(KeyStroke key, String opName, boolean pressed, int direction) {
		
		// direction: 0, 1, 2, 3 = Up, Right, Down, Left
		
		if(direction > 3 || direction < 0) {
			return;
		}
		
		AbstractAction dirKeyAct = new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent arg0) {
				
//				System.out.println("Key " + key + " was pressed.");
				
				directionKeys[direction] = pressed;
				
				Vector2 dir = new Vector2();
				
				if(directionKeys[0]) {
					dir.add(Vector2.scalarProduct(Vector2.j, -1));
				}
				if(directionKeys[1]) {
					dir.add(Vector2.i);
				}
				if(directionKeys[2]) {
					dir.add(Vector2.j);
				}
				if(directionKeys[3]) {
					dir.add(Vector2.scalarProduct(Vector2.i, -1));
				}
				
				int mode = (dir.magnitude()==0) ? -1 : (int) ((dir.theta()*8)/(2*Math.PI));
//				System.out.println("Mode is " + (mode+1) + ", key state is: "
//				 + directionKeys[0] + ", "
//				 + directionKeys[1] + ", "
//				 + directionKeys[2] + ", "
//				 + directionKeys[3] + ", and angle is: " + dir.theta());
				
				if(mode >= 0) {
					cam1.setMode(mode+3);
				}
				else {
					cam1.setMode(0);
				}
			}
		};
		
		graphics.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(key, opName);
		
		graphics.getActionMap().put(opName, dirKeyAct);
		
//		System.out.println("Key: " + key + ", assigned to " + opName + ", and its directions is " + direction);
		
	}
	
	public void setShift(Vector2 nShift) {
		cam1.setPos(nShift.toDoubleArray());
	}
	
	public void addShift(Vector2 add) {
		add.add(new Vector2(cam1.getPos()));
		cam1.setPos(add.toDoubleArray());
	}
	
	public double[] getShift() {
		return cam1.getPos();
	}
	
	/**
	 * Set the scalar. Will throw an Arithmetic Exception if the scale is set to 0.
	 * @param nScale scale to be set to.
	 */
	public void setScale(double nScale) {
		if(nScale == 0.0) {
			throw new ArithmeticException("Cannot scale by zero!");
		}
		scale = nScale;
	}
	
	/**
	 * Multiply the current scale by a scalar. Will throw an Arithmetic Exception if trying to multiply by 0.
	 * @param scaleMult The scalar to apply to the scale.
	 */
	public void multScale(double scaleMult) {
		if(scaleMult == 0.0) {
			throw new ArithmeticException("Cannot scale by zero!");
		}
		scale *= scaleMult;
	}
	
	/**
	 * Multiply the current scale by a scalar. Will throw an Arithmetic Exception if trying to multiply by 0.
	 * @param scaleAdd The amount to add to the scale.
	 */
	public void addScale(double scaleAdd) {
		if(scale + scaleAdd == 0) {
			throw new ArithmeticException("Cannot scale by zero!");
		}
		scale += scaleAdd;
	}
	
	public double getScale() {
		return scale;
	}
	
	/**
	 * This function scales first and then shifts. This function is intended to be used in the draw function of @GSObject.
	 * @param pos A double array representing the real position.
	 * @return A double representing the position on the screen.
	 */
	public double[] transform(double[] pos) {
		
//		return pos;
		
		Vector2 screenPos = new Vector2(pos);
		screenPos.scalarProduct(-1);
		screenPos.add(cam1.getPos());
		screenPos.scalarProduct(-1*scale);
		double[] scrnCenter = {graphics.getFrame().getSize().getWidth()/2, graphics.getFrame().getSize().getHeight()/2};
		screenPos.add(scrnCenter);
		return screenPos.toDoubleArray();
	}

}
