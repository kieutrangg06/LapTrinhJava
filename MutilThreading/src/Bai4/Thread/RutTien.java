package Bai4.Thread;

import Bai4.Thread.ATM;

public class RutTien extends Thread {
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
