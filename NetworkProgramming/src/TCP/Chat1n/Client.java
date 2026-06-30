package TCP.Chat1n;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	public static void main(String[] args) {
		String serIP="localhost";
		int port=1234;
		try {
			Socket socket=new Socket(serIP,port);
			System.out.println("Connected");
			
			Scanner scanner=new Scanner(System.in);
			
			BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
			
//			while(true) {
				//Trả lời Server 
				System.out.println("To Server:");
				String repServer=scanner.nextLine();
				out.println(repServer);
//				if (repServer.equalsIgnoreCase("exit")) break;
				
				//Đọc từ Server
				String messServer=in.readLine();
//				if (messServer == null || messServer.equalsIgnoreCase("exit")) break;
				System.out.println("Server:"+messServer);
//			}
			
			socket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
