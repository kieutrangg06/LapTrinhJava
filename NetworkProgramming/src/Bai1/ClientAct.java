package Bai1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientAct implements Runnable {
	private Socket socket;
	
	
	public ClientAct(Socket socket) {
		super();
		this.socket = socket;
	}


	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			Scanner scanner=new Scanner(System.in);
			
			BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
			
			 // Luồng nhận tin nhắn từ client
//			Thread receive=new Thread(new Runnable() {
//				
//				@Override
//				public void run() {
//					// TODO Auto-generated method stub
//					while(true) {
//						try {
//							String messClient=in.readLine();
//							if (messClient == null || messClient.equalsIgnoreCase("exit")) break;
//							System.out.println("Client:"+messClient);
//						} catch (IOException e) {
//							// TODO Auto-generated catch block
//							e.printStackTrace();
//						}
//					}
//				}
//			});
//			receive.start();
			
			Thread receive=new Thread(()->{
				while(true) {
					try {
						String messClient=in.readLine();
						if (messClient == null || messClient.equalsIgnoreCase("exit")) break;
						System.out.println("Client:"+messClient);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			});
			receive.start();
			
			// Luồng gửi tin nhắn từ Server
			while(true) {
				System.out.println("To Client:");
				String repClient=scanner.nextLine();
				out.println(repClient);
				if (repClient.equalsIgnoreCase("goodbye")) break;
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
