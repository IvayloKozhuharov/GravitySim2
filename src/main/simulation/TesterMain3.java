package main.simulation;

import javax.swing.KeyStroke;

import main.datastructures.Vector2;

public class TesterMain3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(KeyStroke.getKeyStroke("released UP"));
		System.out.println(KeyStroke.getKeyStroke("W"));
		System.out.println(KeyStroke.getKeyStroke("released W"));
		System.out.println(KeyStroke.getKeyStroke('/'));
		System.out.println(KeyStroke.getKeyStroke("SPACE"));
		System.out.println(KeyStroke.getKeyStroke("released SPACE"));
		
		Vector2 test = Vector2.polarVec(4*Math.PI/2, 20);
		System.out.println(test);
		
	}

}
