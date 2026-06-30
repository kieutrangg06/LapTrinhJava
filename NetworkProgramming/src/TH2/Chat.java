package TH2;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Chat {
    private Socket socket;

    public Chat(Socket socket) throws IOException {
        this.socket = socket;
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        
        Thread receive=new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				while(true) {
					try {
						String msg= in.readLine();
						System.out.println("Đối phương: " + msg);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
		});
        receive.start();
        
        Thread send=new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				Scanner scanner = new Scanner(System.in);
				while(true) {
					String msg = scanner.nextLine();
                    out.println(msg);
				}
			}
		});
        send.start();
    }
}
