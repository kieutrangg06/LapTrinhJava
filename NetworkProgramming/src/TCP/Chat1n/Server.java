package TCP.Chat1n;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
	public static void main(String[] args) {
		int port=1234;
		try {
			ServerSocket serverSocket=new ServerSocket(port);
			System.out.println("Ready");
			
			while(true) {
				Socket socket=serverSocket.accept();
				System.out.println("Connected");
				
				Scanner scanner=new Scanner(System.in);
				
				BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
				PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
				
//				while(true) {
					//Đọc từ Client
					String messClient=in.readLine();
//					if (messClient == null || messClient.equalsIgnoreCase("exit")) break;
					System.out.println("Client:"+messClient);
					
					//Trả lời Client 
					System.out.println("To Client:");
					String repClient=scanner.nextLine();
					out.println(repClient);
//					if (repClient.equalsIgnoreCase("exit")) break;
//				}
					
				socket.close();
				serverSocket.close();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
