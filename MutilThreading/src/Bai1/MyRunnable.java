package Bai1;

public class MyRunnable implements Runnable{
	private String text;

	public MyRunnable(String text) {
		super();
		this.text = text;
	}


	@Override
	public void run() {
		// TODO Auto-generated method stub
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
