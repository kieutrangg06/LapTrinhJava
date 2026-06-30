package Bai2;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class Server {
	public static void main(String[] args) throws IOException, InterruptedException {
		int port=1234;
		
		DatagramSocket socket = new DatagramSocket(port);
		
		System.out.println("Ready to connect");

		
		List<InfoClients> clients = new CopyOnWriteArrayList<>();
		
		new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				byte[] buffer = new byte[1024];
				
				while(true) {
					DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
					try {
						socket.receive(packet);
						
						InetAddress clientAddress = packet.getAddress();
	                    int clientPort = packet.getPort();
	                    
	                    String received = new String(packet.getData(), 0, packet.getLength());

	                    if (received.equals("Exit")) {
	                        for (InfoClients client : clients) {
	                            if (client.address.equals(clientAddress) && client.port == clientPort) {
	                                clients.remove(client);
	                                System.out.println("Remove Client: " + clientAddress + "-" + clientPort);
	                                System.out.println("Count:"+clients.size());
	                                break;
	                            }
	                        }
	                        continue;
	                    }

	                    boolean find = false;
	                    for (InfoClients client : clients) {
	                        if (client.address.equals(clientAddress) && client.port == clientPort) {
	                            client.act = System.currentTimeMillis();
	                            find = true;
	                            break;
	                        }
	                    }

	                    if (!find) {
	                        clients.add(new InfoClients(clientAddress, clientPort));
	                        System.out.println("Add Client:" + clientAddress + "-" + clientPort);
	                    }

					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		}).start();
		
		while(true) {
			String currentTime = new SimpleDateFormat("HH:mm:ss").format(new Date());
            byte[] data = currentTime.getBytes();
            
            long now = System.currentTimeMillis();
            
            for (InfoClients client : clients) {
					DatagramPacket timePacket = new DatagramPacket(data, data.length, client.address, client.port);
		            socket.send(timePacket);
			}
            Thread.sleep(1000);
		}
	}
}
