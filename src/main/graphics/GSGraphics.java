package main.graphics;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.util.Iterator;
import java.util.List;

import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JFrame;
import javax.swing.JLabel;

import main.objects.GSObject;

/**
 * A manager class that takes care of the the @JFrame and asks each @GSObject in the simulation to draw themselves.
 */
public class GSGraphics extends Canvas{
	
	private static final long serialVersionUID = 1L;
	private JFrame frame;
	private JLabel keyListener;
	private List<GSObject> objs; // A list of all the GSObjects in the simulation.
	private BufferStrategy buffStrat;
	private GraphicsPositionTransformer gpt;
	
	public GSGraphics(int width, int height, List<GSObject> objsIn) {
		objs = objsIn;

		frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Might have to change the close behavior.
		
		this.setSize(width, height);
		frame.getContentPane().add(this);
		
		frame.pack();
		frame.setVisible(true);
		
		this.createBufferStrategy(2);
		buffStrat = this.getBufferStrategy();

		keyListener = new JLabel();
		keyListener.setBackground(Color.white);
		keyListener.setOpaque(false);
		
		gpt = new GraphicsPositionTransformer(objs, this);
		gpt.setScale(0.5);
		
	}
	
	public long getUID() {
		return serialVersionUID;
	}
	
	protected JFrame getFrame() {
		return frame;
	}
	
	/**
	 * Returns the @InputMap from a @JLabel managed by the @GSGraphics object.
	 * @return the Input Map
	 */
	protected InputMap getInputMap() {
		return keyListener.getInputMap();
	}

	/**
	 * Returns the @ActionMap from a @JLabel managed by the @GSGraphics object.
	 * @return the Action Map
	 */
	protected ActionMap getActionMap() {
		return keyListener.getActionMap();
	}

	/**
	 * Calls draw on all objects.
	 */
	public void render() {
		Graphics g = buffStrat.getDrawGraphics();
		g.clearRect(0, 0, frame.getWidth(), frame.getHeight());
//		System.out.println("Width: " + frame.getWidth() + ", Height: " + frame.getHeight());
		
		g.setColor(Color.BLACK);
		Iterator<GSObject> itr = objs.iterator();
		
		while(itr.hasNext()) {
			itr.next().draw(g, gpt);
		}
		
		g.dispose();
		buffStrat.show();
	}
	
}
