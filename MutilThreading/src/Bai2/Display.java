package Bai2;

public class Display extends Thread {
	public static void main(String[] args) {
		Input input=new Input();
		Area area=new Area(input);
		Perimeter per=new Perimeter(input);
		input.start();
		try {
			input.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		area.start();
		per.start();
		try {
			area.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			
			per.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Area:"+area.getArea());
		System.out.println("Perimeter:"+per.getPer());
	}
}
