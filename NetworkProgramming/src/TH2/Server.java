package TH2;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	static int max=100;
	static String[] name=new String[max];
	static InetSocketAddress[] addresses=new InetSocketAddress[max];
	static int countClient=0;
	
	public static void main(String[] args) {
		int port=12345;
		try {
			ServerSocket serverSocket = new ServerSocket(port);
			System.out.println("Server đang chạy...");
			
			while(true) {
				Socket socket = serverSocket.accept();
				new Thread(new ClientAct(socket)).start();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
