package TH1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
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
			
			//Đọc từ Client
			double a=Double.parseDouble(in.readLine());
			double b = Double.parseDouble(in.readLine());
	        String dau = in.readLine();
	        
	        System.out.println("a = " + a +";"+dau+"; b = " + b);
	        
	        double result = 0;
            switch (dau) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/":
                    if (b != 0) result = a / b;
                    else {
                        out.println("Lỗi: Chia cho 0!");
                    }
                    break;
                default:
                    out.println("Lỗi: Phép toán không hợp lệ!");
            }
            
            //Trả lời Client 
            out.println(result);
            System.out.println("Kết quả: " + result);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
