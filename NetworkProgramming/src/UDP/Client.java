package UDP;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Client {
	public static void main(String[] args) throws IOException {
		int port=1234;
		
		//Tạo socket port ngẫu nhiên để gửi nhận
        DatagramSocket socket = new DatagramSocket();
        //Địa chỉ của server
        InetAddress serverAddress = InetAddress.getByName("localhost");
        
        // Gửi tin nhắn đầu tiên để báo server
        String hello = "Hello Server!";
        //nội dung tin nhắn dưới dạng byte
        byte[] helloData = hello.getBytes();
        //gói dữ liệu cần gửi
        DatagramPacket helloPacket = new DatagramPacket(helloData, helloData.length, serverAddress, port);
        socket.send(helloPacket);
        
        System.out.println("Connected Server: " + serverAddress.getHostAddress() + "-" + port);
        
        // Luồng nhận
        new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				while (true) {
                    byte[] buffer = new byte[1024];
                    DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                    try {
						socket.receive(packet);
						String msg = new String(packet.getData(), 0, packet.getLength());
	                    System.out.println("[Server]: " + msg);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
                }
			}
		}).start();
        
        // Gửi
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String message = scanner.nextLine();
            byte[] data = message.getBytes();
            DatagramPacket packet = new DatagramPacket(data, data.length, serverAddress, port);
            socket.send(packet);
        }
	}
}
