package Bai4.Thread;

import java.util.Scanner;
import Bai4.Thread.ATM;

public class NapTien extends Thread {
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
//		while(atm.getSoDu()<soTienRut) {
//			System.out.println("So tien can nap:");
//			double soTienNap=scanner.nextDouble();
//			atm.napTien(soTienNap);
//		}
		
		while (true){
            if (atm.getSoDu()<soTienRut){
                System.out.print("So tien can nap: ");
                double soTienNap = scanner.nextDouble();
                atm.napTien(soTienNap);
            }
            if (atm.getSoDu() >= soTienRut) {
                System.out.println("Đủ tiền để rút! Dừng nạp.");
                break;
            }
        }
	}
}
