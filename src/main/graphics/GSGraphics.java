package main.graphics;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.Iterator;
import java.util.List;

import javax.swing.JComponent;
import javax.swing.JFrame;

import main.objects.GSObject;

/**
 * A manager class that takes care of the the @JFrame and asks each @GSObject in the simulation to draw themselves.
 */
public class GSGraphics extends JComponent{
	
	private static final long serialVersionUID = 1L;
	private JFrame frame;
	private List<GSObject> objs; // A list of all the GSObjects in the simulation.
	private GraphicsPositionTransformer gpt;
	private int width; private int height;
	
	public GSGraphics(int width, int height, List<GSObject> objsIn) {
		objs = objsIn;

		frame = new JFrame();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Might have to change the close behavior.
		
		this.width = width;
		this.height = height;
		frame.add(this);
		
		frame.setSize(width, height);
		frame.setVisible(true);
		
		gpt = new GraphicsPositionTransformer(objs, this);
//		gpt.setScale(0.5);
		
	}
	
	public long getUID() {
		return serialVersionUID;
	}
	
	protected JFrame getFrame() {
		return frame;
	}
	
	/**
	 * Calls draw on all objects.
	 */
	public void paintComponent(Graphics g) {
		g.clearRect(0, 0, frame.getWidth(), frame.getHeight());
//		System.out.println("Width: " + frame.getWidth() + ", Height: " + frame.getHeight());
		
		g.setColor(Color.BLACK);
		Iterator<GSObject> itr = objs.iterator();
		
		while(itr.hasNext()) {
			itr.next().draw(g, gpt);
		}
		
		g.dispose();
	}
	
	public Dimension getPreferedDimension() {
		return new Dimension(width, height);
	}
	
}
