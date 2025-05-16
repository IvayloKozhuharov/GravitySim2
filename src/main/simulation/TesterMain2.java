package main.simulation;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import main.datastructures.Vector2;
import main.graphics.GSGraphics;
import main.objects.GSObject;
import main.objects.SimpleObject;

public class TesterMain2 {
	
	public static void main(String[] args) {

		SimpleObject testObj1 = new SimpleObject(25, 10, new Vector2(300, 800), new Vector2(11, 0));
//		SimpleObject testObj2 = new SimpleObject(25, 10, new Vector2(300, 200), new Vector2(-7, 0));
//		SimpleObject testObj3 = new SimpleObject(100, 40, new Vector2(300, 500), new Vector2(1, 0));
//		PinnedObject testObj4 = new PinnedObject(0, 20, new Vector2(400, 600), true);
		List<GSObject> objs = new ArrayList<GSObject>();
		objs.add(testObj1);
//		objs.add(testObj2);
//		objs.add(testObj3);
//		objs.add(testObj4);
		double timeStep = 0.005;
		testObj1.setTimeStep(timeStep);
		testObj1.setColor(Color.BLUE);
		testObj1.setDebug(true);
//		testObj2.setTimeStep(timeStep);
//		testObj2.setColor(Color.PINK);
//		testObj2.setDebug(true);
//		testObj3.setTimeStep(timeStep);
//		testObj3.setColor(Color.RED);
//		testObj3.setDebug(true);
//		testObj4.setTimeStep(timeStep);
//		testObj4.setColor(Color.MAGENTA);
//		double[] nVel = {10.0, 4.0};
//		testObj4.setVel(nVel);
		
		System.out.println("FIRST CHECKPOINT!!!\n");
		for(GSObject obj : objs) {
			System.out.println(obj);
		}
		
//		Vector2 obj1Acc = testObj1.accGrav(testObj2);
//		Vector2 obj2Acc = testObj2.accGrav(testObj1);
//		
//		System.out.println("This is the acceleration experienced by Obj1 " + obj1Acc + ", and has a magnitude of: " + obj1Acc.magnitude());
//		System.out.println("This is the acceleration experienced by Obj2 " + obj2Acc + ", and has a magnitude of: " + obj2Acc.magnitude());
//		
//		System.out.println("\n");
		
//		System.out.println(objs);
		
		GSGraphics graphics = new GSGraphics(1000, 2000, objs);

		System.out.println("SECOND CHECKPOINT!!!\n");
		for(GSObject obj : objs) {
			System.out.println(obj);
		}
		
		
//		TimeKeeper slug = new TimeKeeper(objs, graphics, 8, 2);
		TimeKeeper slug = new TimeKeeper(objs, graphics, 100, 10);
		Thread main = new Thread(slug);
		main.start();
		
		try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("THIRD CHECKPOINT!!!\n");
		for(GSObject obj : objs) {
			System.out.println(obj);
		}
		
		
	}
	
}
