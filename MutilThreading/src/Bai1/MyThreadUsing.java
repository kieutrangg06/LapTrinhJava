package Bai1;

public class MyThreadUsing {
	public static void main(String[] args) {
		MyThread t1=new MyThread("Hello from sub thread 1");
		t1.start();
		
		MyThread t2=new MyThread("Hello from sub thread 2");
		t2.start();
		for(int i=0;i<10;i++) {
			System.out.println("Hello from main thread");
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
