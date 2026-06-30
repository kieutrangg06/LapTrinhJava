package Bai4.Thread;

import java.util.Scanner;

import Bai4.Thread.ATM;
import Bai4.Thread.NapTien;
import Bai4.Thread.RutTien;

public class ATMUsing {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("So tien can rut:");
		double soTienRut=scanner.nextDouble();
		ATM atm=new ATM();
		RutTien rut=new RutTien(atm, soTienRut);
		NapTien nap=new NapTien(atm, soTienRut);
		rut.start();
		nap.start();
	}
}
