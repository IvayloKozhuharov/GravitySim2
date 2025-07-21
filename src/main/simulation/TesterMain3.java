package main.simulation;

import javax.swing.KeyStroke;
import java.io.File;
import java.io.IOException;
import java.util.List;

import main.datastructures.SimConfig;
import main.datastructures.Vector2;
import main.graphics.GSGraphics;
import main.objects.GSObject;
import main.objects.SimpleObject;
import main.utility.YamlGSObjectInterpreter;
import main.utility.YamlSimConfig;

public class TesterMain3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		System.out.println(KeyStroke.getKeyStroke("released UP"));
//		System.out.println(KeyStroke.getKeyStroke("W"));
//		System.out.println(KeyStroke.getKeyStroke("released W"));
//		System.out.println(KeyStroke.getKeyStroke('/'));
//		System.out.println(KeyStroke.getKeyStroke("SPACE"));
//		System.out.println(KeyStroke.getKeyStroke("released SPACE"));
//		
//		Vector2 test = Vector2.polarVec(4*Math.PI/2, 20);
//		System.out.println(test);
		
		List<GSObject> objs = YamlGSObjectInterpreter.readObjects("config/physObjs.yaml");
		SimConfig conf = YamlSimConfig.readConfig("config/simConfig.yaml");
		
		double timeStep = conf.getTimeStep();
		
		for(GSObject obj : objs) {
			System.out.println(obj + "\n");
			obj.setTimeStep(timeStep);
		}
		
		GSGraphics graphics = new GSGraphics(conf.getWidth(), conf.getHeight(), objs);

		TimeKeeper slug = new TimeKeeper(objs, graphics, conf.getRef(), conf.getDT());
		Thread main = new Thread(slug);
		main.start();
		
	}

}
