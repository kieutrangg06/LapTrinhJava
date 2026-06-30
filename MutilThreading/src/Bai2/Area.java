package Bai2;

public class Area extends Thread {
	private Input input;
	private double area;

	public Area(Input input) {
		super();
		this.input = input;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
		area=input.getWidth()*input.getHeight();
	}

	public Input getInput() {
		return input;
	}

	public void setInput(Input input) {
		this.input = input;
	}

	public double getArea() {
		return area;
	}

	public void setArea(double area) {
		this.area = area;
	}
	
	

}
