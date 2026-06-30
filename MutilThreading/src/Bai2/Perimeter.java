package Bai2;

public class Perimeter extends Thread {
	private Input input;
	private double per;
	public Perimeter(Input input) {
		super();
		this.input = input;
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
		per=(input.getHeight()+input.getWidth())*2;
	}
	public Input getInput() {
		return input;
	}
	public void setInput(Input input) {
		this.input = input;
	}
	public double getPer() {
		return per;
	}
	public void setPer(double per) {
		this.per = per;
	}
	
}
