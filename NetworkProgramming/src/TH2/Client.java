package TH2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	static String serIP="localhost";
	static int serPort=12345;
	
	public static void main(String[] args) throws IOException {
		Scanner scanner = new Scanner(System.in);
        System.out.print("Tên người dùng: ");
        String username = scanner.nextLine();
        System.out.print("Port của bạn (nên > 2000): ");
        int myPort = scanner.nextInt();
        
        registerToServer(username, myPort);
        
		System.out.print("Bạn muốn (1) kết nối tới người khác hay (2) chờ người khác kết nối? ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 1) {
            // Chủ động kết nối
            System.out.print("Nhập tên người dùng muốn kết nối: ");
            String targetUser = scanner.nextLine();
            
			InetSocketAddress address = queryFromServer(targetUser);
			if (address != null) {
	           System.out.println("Đang kết nối đến " + address);
	           Socket socket = new Socket(address.getAddress(), address.getPort());
	           new Chat(socket);
	        } else {
	           System.out.println("Không tìm thấy người dùng.");
	        }
			
        } else {
            // Bị động – chờ người khác kết nối
            ServerSocket serverSocket = new ServerSocket(myPort);
			System.out.println("Đang chờ người khác kết nối...");
	        Socket socket = serverSocket.accept();
	        System.out.println("Có người đã kết nối!");
	        new Chat(socket);
        }
	}
	
	private static void registerToServer(String username, int port) throws IOException {
        Socket socket = new Socket(serIP,serPort);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println("REGISTER|" + username + "|" + port);
        socket.close();
    }
	
	private static InetSocketAddress queryFromServer(String username) throws IOException {
        Socket socket = new Socket(serIP, serPort);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        out.println("QUERY|" + username);
        String response = in.readLine();

        socket.close();

        if (response.startsWith("FOUND")) {
            String[] parts = response.split("\\|");
            return new InetSocketAddress(parts[1], Integer.parseInt(parts[2]));
        } else {
            return null;
        }
    }
}
