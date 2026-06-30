package Bai4.Runnable;

import java.util.Scanner;

public class RutTien implements Runnable {
	private ATM atm;
	private double soTienRut;

	public RutTien(ATM atm, double soTienRut) {
		super();
		this.atm = atm;
		this.soTienRut = soTienRut;
	}

	@Override
	public void run() {
		atm.rutTien(soTienRut);
	}
}
