package Bai3;

public class RandomUsing {
	public static void main(String[] args) {
		int count=7, sum=0;
		
		RandomNum[] thrNums=new RandomNum[count];
		
		//Chạy tuần tự 
//		for(int i=0;i<count;i++) { 
//			thrNums[i]=new RandomNum();
//			thrNums[i].start();
//			try {
//				thrNums[i].join();
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
		
		//Chạy song song 
//		for(int i=0;i<count;i++) {
//			thrNums[i]=new RandomNum();
//		}
//		
//		for(int i=0;i<count;i++) {
//			thrNums[i].start();
//		}
//		
//		for(int i=0;i<count;i++) {
//			try {
//				thrNums[i].join();
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
		
		for(int i=0;i<count;i++) {
			sum+=thrNums[i].getNum();
		}
		
		System.out.println("Sum:"+sum);
		
	}
}
