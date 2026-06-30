package UDP;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Server {
	public static void main(String[] args) throws IOException {
		int port=1234;
		//Tạo 1 socket gắn với cổng, để nhận dữ liệu từ Client
		DatagramSocket socket=new DatagramSocket(port);
		System.out.println("Ready");
			
		//mảng buffer để nhận dữ liệu
		byte[] buffer=new byte[1024];
		//Gói chứa dữ liệu đến
		DatagramPacket packet=new DatagramPacket(buffer, buffer.length);
		//Chờ nhận dữ liệu từ client
		socket.receive(packet);
		
		//Lấy IP và port của client, để có thể gửi lại đúng nơi
		InetAddress clientAddress=packet.getAddress();
		int clientPort=packet.getPort();
		
		System.out.println("Connetced Client:"+clientAddress+"-"+clientPort);
		
		// Hiển thị tin nhắn thật sự mà Client gửi
		System.out.println("[Client]:"+new String(packet.getData(),0,packet.getLength()));
		
		// Luồng nhận
		new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				while(true) {
					//mảng đệm mới cho mỗi lần nhận
					byte[] recvBuf=new byte[1024];
					DatagramPacket recvPacket=new DatagramPacket(recvBuf, recvBuf.length);
					try {
						//tiếp tục nhận gói tin
						socket.receive(recvPacket);
						//chuyển byte[] về chuỗi để hiển thị
						String msg=new String(recvPacket.getData(),0,recvPacket.getLength());
						System.out.println("[Client]:"+msg);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}).start();
		
		// Gửi
		Scanner scanner=new Scanner(System.in);
		while(true) {
			String msg=scanner.nextLine();
			//Chuyển chuỗi thành byte[]
			byte[] data=msg.getBytes();
			// để gửi dữ liệu đến đúng địa chỉ/port client
			DatagramPacket sendPacket=new DatagramPacket(data, data.length,clientAddress,clientPort);
			socket.send(sendPacket);
		}
	}
}
