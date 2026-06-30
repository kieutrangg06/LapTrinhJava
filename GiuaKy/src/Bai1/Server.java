package Bai1;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Server {
	public static void main(String[] args) throws IOException, InterruptedException {
		int port=1234;
		
		DatagramSocket socket = new DatagramSocket(port);
		System.out.println("Ready to connect");
		
		byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        
        InetAddress clientAddress = packet.getAddress();
        int clientPort = packet.getPort();
        
        System.out.println("Connetced Client:"+clientAddress+"-"+clientPort);
        
        while (true) {
        	String currentTime = new SimpleDateFormat("HH:mm:ss").format(new Date());
            byte[] data = currentTime.getBytes();
            DatagramPacket timePacket = new DatagramPacket(data, data.length, clientAddress, clientPort);
            socket.send(timePacket);

            Thread.sleep(1000);
        }
	}
}

