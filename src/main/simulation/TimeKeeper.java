package main.simulation;

import java.util.List;

import main.graphics.GSGraphics;
import main.objects.GSObject;
import main.utility.Timer;

public class TimeKeeper implements Runnable {
	
	List<GSObject> objs;
	GSGraphics canvas;
	boolean run = true;
	int ref; // How many physics updates to complete in between each graphical update.
	int dT; // How long to sleep between updates.
	
	public TimeKeeper(List<GSObject> objs, GSGraphics canvas, int ref, int dT) {
		this.objs = objs;
		this.canvas = canvas;
		this.ref = ref;
		this.dT = dT;
	}
	
	/**
	 * Stops the refresh loop in the thread.
	 */
	public void stop() {
		run = false;
	}
	
	@Override
	public void run() {
		
		int br = 0;
		
		while(run) {
			try {
				Thread.sleep(dT);
			} catch(InterruptedException e) {
				e.printStackTrace();
			}
			br++;
			Thread tPhys = new Thread(new PhysicsUpdater(objs)); // Calls the physics update every cycle.
			tPhys.start();
			if(br >= ref) {
				br = 0;
				Thread tGraph = new Thread(new GraphicsUpdater(canvas, tPhys, dT)); // Calls the graphics update once every time ref ticks.
				tGraph.start();
			}
		}
		
	}
	
}

// PRIVATE HELPER CLASSES

/**
 * Performs the physics update.
 */
class PhysicsUpdater implements Runnable {
	
	List<GSObject> objs;
	
	public PhysicsUpdater(List<GSObject> objs) {
		this.objs = objs;
	}
	
	@Override
	public void run() {
		
		for(GSObject itr:objs) {
			itr.accelerateG(objs);
		}
		
		for(GSObject itr:objs) {
			itr.step();
		}
		
		
		// Collision Check
		
//		for(GSObject itr:objs) {
//			
//		}
		
	}
	
}

/**
 * Performs the graphics update after the physics update has completed.
 */
class GraphicsUpdater implements Runnable {
	
	GSGraphics canvas;
	Thread tPhys;
	int dT;
//	Timer timer;
	
	public GraphicsUpdater(GSGraphics canvas, Thread tPhys, int dT) {
		this.canvas = canvas;
		this.tPhys = tPhys;
		this.dT = dT;
//		timer = new Timer(1);
	}
	
	@Override
	public void run() {
		try {
			tPhys.join(Math.max((dT-5), 1));
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
//		timer.startTimer(0);
		canvas.repaint();
//		long time1 = timer.reset(0);
//		Thread printerThread1 = new Thread() {
//			public void run() {
//				if(time1 > 0) {
//					System.out.println("Graphics: Repaint executed in: " + time1 + "ms");
//				}
//			}
//		};
//		printerThread1.start();
	}
	
}
