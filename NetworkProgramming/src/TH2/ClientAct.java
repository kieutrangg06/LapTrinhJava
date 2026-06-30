package TH2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.Socket;

public class ClientAct implements Runnable {
	private Socket socket;

	public ClientAct(Socket socket) {
		super();
		this.socket = socket;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
			
			String request=in.readLine();
			String[]parts=request.split("\\|");
			
			if(parts[0].equals("REGISTER")) {
				String username = parts[1];
                int port = Integer.parseInt(parts[2]);
                
                boolean check=false;
                for (int i = 0; i <Server.countClient; i++) {
                	if(Server.name[i].equals(username)) {
                		Server.addresses[i]=new InetSocketAddress(socket.getInetAddress(),port);
                		check=true;
                		break;
                	}
				}
                
                if (!check && Server.countClient < Server.max) {
                	Server.name[Server.countClient] = username;
                	Server.addresses[Server.countClient] = new InetSocketAddress(socket.getInetAddress(), port);
                	Server.countClient++;
                }
                
                out.println("REGISTERED");
                System.out.println(username + " đã đăng ký: " + socket.getInetAddress().getHostAddress() + ":" + port);
			}
			
			else if (parts[0].equals("QUERY")) {
				String target = parts[1];
				
				boolean found = false;
				for (int i = 0; i < Server.countClient; i++) {
                    if (Server.name[i].equals(target)) {
                        InetSocketAddress addr = Server.addresses[i];
                        out.println("FOUND|" + addr.getAddress().getHostAddress() + "|" + addr.getPort());
                        found = true;
                        break;
                    }
                    
                    if (!found) out.println("NOT_FOUND");
                }
			}
			
			socket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
