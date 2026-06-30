package TH1;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	public static void main(String[] args) {
		int port = 1234;
		try {
			ServerSocket serverSocket = new ServerSocket(port);
			System.out.println("Ready");
			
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
