package main.simulation;

import java.util.*;

import main.datastructures.*;
import main.objects.GSObject;
import main.objects.SimpleObject;

public class TesterMain {

	public static void main(String[] args) {
		
		Vector2 testVec1 = new Vector2(1, 0.5);
		Vector2 testVec2 = new Vector2(1, 2);
		System.out.println("Theta of testVec1 is " + testVec1.theta() + ", and its quadrant is " + testVec1.quadrant());
		System.out.println("Theta of testVec2 is " + testVec2.theta() + ", and its quadrant is " + testVec2.quadrant());
		System.out.println("Dot product of testVec1 and testVec2 is " + testVec1.dotProduct(testVec2));
		
		SimpleObject testObj1 = new SimpleObject(1000, 50, new Vector2(500, 800), new Vector2(20.412, 0));
		SimpleObject testObj2 = new SimpleObject(1000, 50, new Vector2(500, 200), new Vector2(-20.412, 0));
		List<GSObject> objs = new ArrayList<GSObject>();
		objs.add(testObj1);
		objs.add(testObj2);
		int simSteps = 80;
		double timeStep = 0.25;
		testObj1.setTimeStep(timeStep);
		testObj2.setTimeStep(timeStep);
		
		Vector2 obj1Acc = testObj1.accGrav(testObj2);
		Vector2 obj2Acc = testObj2.accGrav(testObj1);
		
		System.out.println("This is the acceleration experienced by Obj1 " + obj1Acc + ", and has a magnitude of: " + obj1Acc.magnitude());
		System.out.println("This is the acceleration experienced by Obj2 " + obj2Acc + ", and has a magnitude of: " + obj2Acc.magnitude());
		
		System.out.println("\n");

		for(int br = 0; br < simSteps; br++) {
			testObj1.accelerateG(objs);
			testObj2.accelerateG(objs);
			testObj1.step();
			testObj2.step();
			
			obj1Acc = testObj1.accGrav(testObj2);
			obj2Acc = testObj2.accGrav(testObj1);
			
			System.out.println("This is the acceleration experienced by Obj1 " + obj1Acc + ", and has a magnitude of: " + obj1Acc.magnitude());
			System.out.println(testObj1);
			System.out.println("This is the acceleration experienced by Obj2 " + obj2Acc + ", and has a magnitude of: " + obj2Acc.magnitude());
			System.out.println(testObj2);
			System.out.println("\n");
			
		}
		
	}

}
