package Bai4.Thread;

public class ATM {
	private double soDu=0;

	public ATM() {
	}
	
	public synchronized void napTien(double soTienNap) {
		soDu+=soTienNap;
		System.out.println("Da nap:"+soTienNap+"So du:"+soDu);
		notify();
	}
	
	public synchronized void rutTien(double soTienRut) {
		while(true) {
		while(soTienRut>soDu) {
			System.out.println("So du ko du, cho nap them tien");
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		soDu-=soTienRut;
		System.out.println("Da rut:"+soTienRut+"So du:"+soDu);
	}
	}
	public double getSoDu() {
		return soDu;
	}
}
