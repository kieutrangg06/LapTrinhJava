package Bai2;

import java.util.Scanner;

public class Input extends Thread {
	private double width,height;

	public Input() {
		super();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Enter width,height:");
			width=scanner.nextDouble();
			height=scanner.nextDouble();
		}
	
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}
	

	
}
