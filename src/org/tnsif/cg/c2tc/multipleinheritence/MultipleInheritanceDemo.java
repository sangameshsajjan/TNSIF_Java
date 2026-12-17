package org.tnsif.cg.c2tc.multipleinheritence;

interface Camera{
	void takePhoto();
}

interface MusicPlayer{
	void playMusic();
}

class SmartPhone implements Camera, MusicPlayer{

	@Override
	public void playMusic() {
		
		System.out.println("Playing music on a smartphone");
		
	}

	@Override
	public void takePhoto() {
		
		System.out.println("Taking picture on a smartphone");
		
	}
	
}

public class MultipleInheritanceDemo {
	
	public static void main(String args[]) {
		SmartPhone smart=new SmartPhone ();
		smart.takePhoto();
		smart.playMusic();
	}

}
