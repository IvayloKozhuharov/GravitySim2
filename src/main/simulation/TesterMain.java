package main.simulation;

import java.awt.Color;
import java.util.*;

import main.datastructures.*;
import main.graphics.GSGraphics;
import main.objects.GSObject;
import main.objects.PinnedObject;
import main.objects.PlayerObject;
import main.objects.SimpleObject;

public class TesterMain {

	public static void main(String[] args) {
		
//		Vector2 testVec1 = new Vector2(1, 0.5);
//		Vector2 testVec2 = new Vector2(1, 2);
//		System.out.println("Theta of testVec1 is " + testVec1.theta() + ", and its quadrant is " + testVec1.quadrant());
//		System.out.println("Theta of testVec2 is " + testVec2.theta() + ", and its quadrant is " + testVec2.quadrant());
//		System.out.println("Dot product of testVec1 and testVec2 is " + testVec1.dotProduct(testVec2));
		
//		SimpleObject testObj1 = new SimpleObject(1000, 50, new Vector2(500, 800), new Vector2(20.412, 0));
//		SimpleObject testObj2 = new SimpleObject(1000, 50, new Vector2(500, 200), new Vector2(-20.412, 0));
//		List<GSObject> objs = new ArrayList<GSObject>();
//		objs.add(testObj1);
//		objs.add(testObj2);
//		double timeStep = 0.005;
//		testObj1.setTimeStep(timeStep);
//		testObj2.setTimeStep(timeStep);

		SimpleObject testObj1 = new SimpleObject(25, 10, new Vector2(300, 800), new Vector2(11, 0));
		SimpleObject testObj2 = new SimpleObject(25, 10, new Vector2(300, 200), new Vector2(-9, 0));
		SimpleObject testObj3 = new SimpleObject(100, 40, new Vector2(300, 500), new Vector2(1, 0));
//		PinnedObject testObj4 = new PinnedObject(0, 20, new Vector2(400, 600), true);
		PlayerObject testObj5 = new PlayerObject(1, 10, new Vector2(500, 500), new Vector2(1, -10), 0, 5, Math.PI/8);
		List<GSObject> objs = new ArrayList<GSObject>();
		objs.add(testObj1);
		objs.add(testObj2);
		objs.add(testObj3);
//		objs.add(testObj4);
		objs.add(testObj5);
		double timeStep = 0.005;
		testObj1.setTimeStep(timeStep);
		testObj1.setColor(Color.BLUE);
//		testObj1.setDebug(true);
		testObj2.setTimeStep(timeStep);
		testObj2.setColor(Color.ORANGE);
//		testObj2.setDebug(true);
		testObj3.setTimeStep(timeStep);
		testObj3.setColor(Color.RED);
//		testObj3.setDebug(true);
//		testObj4.setTimeStep(timeStep);
//		testObj4.setColor(Color.MAGENTA);
//		double[] nVel = {10.0, 4.0};
//		testObj4.setVel(nVel);
		testObj5.setTimeStep(timeStep);
		testObj5.setColor(Color.GREEN);
		testObj5.setDebug(true);
		
//		System.out.println("FIRST CHECKPOINT!!!\n");
//		for(GSObject obj : objs) {
//			System.out.println(obj);
//		}
		
//		Vector2 obj1Acc = testObj1.accGrav(testObj2);
//		Vector2 obj2Acc = testObj2.accGrav(testObj1);
//		
//		System.out.println("This is the acceleration experienced by Obj1 " + obj1Acc + ", and has a magnitude of: " + obj1Acc.magnitude());
//		System.out.println("This is the acceleration experienced by Obj2 " + obj2Acc + ", and has a magnitude of: " + obj2Acc.magnitude());
//		
//		System.out.println("\n");
		
//		System.out.println(objs);
		
		GSGraphics graphics = new GSGraphics(1000, 2000, objs);
		testObj5.registerControls(graphics);

//		System.out.println("SECOND CHECKPOINT!!!\n");
//		for(GSObject obj : objs) {
//			System.out.println(obj);
//		}
		
		
		TimeKeeper slug = new TimeKeeper(objs, graphics, 8, 2);
//		TimeKeeper slug = new TimeKeeper(objs, graphics, 100, 10);
		Thread main = new Thread(slug);
		main.start();
				
//		System.out.println("Width: " + graphics.getFrame().getWidth() + ", Height: " + graphics.getFrame().getHeight());
		
//		try {
//			Thread.sleep(1000);
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
//		System.out.println("THIRD CHECKPOINT!!!\n");
//		for(GSObject obj : objs) {
//			System.out.println(obj);
//		}

		
//		nVel[0] = 0;
//		nVel[1] = 0;
//		testObj4.setVel(nVel);
		
//		for(int br = 0; br < simSteps; br++) {
//			testObj1.accelerateG(objs);
//			testObj2.accelerateG(objs);
//			testObj1.step();
//			testObj2.step();
//			
//			obj1Acc = testObj1.accGrav(testObj2);
//			obj2Acc = testObj2.accGrav(testObj1);
//			
//			System.out.println("This is the acceleration experienced by Obj1 " + obj1Acc + ", and has a magnitude of: " + obj1Acc.magnitude());
//			System.out.println(testObj1);
//			System.out.println("This is the acceleration experienced by Obj2 " + obj2Acc + ", and has a magnitude of: " + obj2Acc.magnitude());
//			System.out.println(testObj2);
//			System.out.println("\n");
//			
//			try {
//				Thread.sleep(25);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//			
//		}
		
	}

}
