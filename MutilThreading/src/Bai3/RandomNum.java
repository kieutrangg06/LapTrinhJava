package Bai3;

import java.util.Random;

public class RandomNum extends Thread{
	private int num;

	public RandomNum() {
		super();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
		Random numRan=new Random();
		num=numRan.nextInt(10)+1;
		System.out.println("Number:"+num);
	}

	public int getNum() {
		return num;
	}
	
}
