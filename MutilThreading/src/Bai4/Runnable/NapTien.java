package Bai4.Runnable;

import java.util.Scanner;

public class NapTien implements Runnable {
	private ATM atm;
	private double soTienRut;
	
	public NapTien(ATM atm, double soTienRut) {
		super();
		this.atm = atm;
		this.soTienRut = soTienRut;
	}

	@Override
	public void run() {
		Scanner scanner = new Scanner(System.in);
		while(atm.getSoDu()<soTienRut) {
			System.out.println("So tien can nap:");
			double soTienNap=scanner.nextDouble();
			atm.napTien(soTienNap);
		}
	}
}
