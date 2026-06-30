package Bai1;

public class MyThread extends Thread {
	private String text;

	public MyThread(String text) {
		super();
		this.text = text;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		super.run();
		for(int i=0; i<10;i++) {
			System.out.println(text);
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
