package Bai2;

import java.net.InetAddress;

public class InfoClients {
	InetAddress address;
    int port;
    long act;
    
	public InfoClients(InetAddress address, int port) {
		super();
		this.address = address;
		this.port = port;
		this.act = System.currentTimeMillis();
	}
    
}
