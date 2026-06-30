package Bai4.Runnable;

import java.util.Scanner;

public class ATMUsing {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("So tien can rut:");
		double soTienRut=scanner.nextDouble();
		ATM atm=new ATM();
		Thread rut=new Thread(new RutTien(atm, soTienRut));
		Thread nap=new Thread(new NapTien(atm, soTienRut));
		rut.start();
		nap.start();
	}
}
