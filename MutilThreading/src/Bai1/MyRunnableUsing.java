package Bai1;

public class MyRunnableUsing {
	public static void main(String[] args) {
		Thread t1=new Thread(new MyRunnable("Hello from sub thread 1"));
		t1.start();
		Thread t2=new Thread(new MyRunnable("Hello from sub thread 2"));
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
