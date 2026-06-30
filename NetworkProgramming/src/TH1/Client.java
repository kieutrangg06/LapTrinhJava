package TH1;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.AbstractAction;
import javax.swing.JButton;

public class Client extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel Jf;
	private JTextField tf1;
	private JTextField tf2;
	private JLabel lbkq;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Client frame = new Client();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Client() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 217, 175);
		Jf = new JPanel();
		Jf.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(Jf);
		Jf.setLayout(null);
		
		JLabel lb1 = new JLabel("Nhap so thu nhat:");
		lb1.setBounds(10, 11, 120, 23);
		Jf.add(lb1);
		
		tf1 = new JTextField();
		tf1.setBounds(119, 12, 69, 20);
		Jf.add(tf1);
		tf1.setColumns(10);
		
		JLabel lblNhapSoThu = new JLabel("Nhap so thu hai:");
		lblNhapSoThu.setBounds(10, 45, 95, 23);
		Jf.add(lblNhapSoThu);
		
		tf2 = new JTextField();
		tf2.setColumns(10);
		tf2.setBounds(119, 46, 69, 20);
		Jf.add(tf2);
		
		lbkq = new JLabel("Ket qua: ");
		lbkq.setBounds(10, 79, 69, 14);
		Jf.add(lbkq);
		
		JButton btn1 = new JButton("+");
		btn1.setBounds(10, 104, 41, 23);
		Jf.add(btn1);
		btn1.addActionListener(new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				sendData("+");
			}
		});
		
		JButton btn2 = new JButton("-");
		btn2.setBounds(49, 104, 41, 23);
		Jf.add(btn2);
		btn2.addActionListener(new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				sendData("-");
			}
		});
		
		JButton btn3 = new JButton("*");
		btn3.setBounds(89, 104, 41, 23);
		Jf.add(btn3);
		btn3.addActionListener(new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				sendData("*");
			}
		});
		
		JButton btn4 = new JButton("/");
		btn4.setBounds(129, 104, 41, 23);
		Jf.add(btn4);
		btn4.addActionListener(new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				sendData("/");
			}
		});
	}
	private void sendData(String dau) {
		String serID="172.20.10.6";
		int port = 1234;
		try {
			Socket socket = new Socket(serID, port);
			PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
			BufferedReader in= new BufferedReader(new InputStreamReader(socket.getInputStream()));
			
			double a = 0, b = 0;
			try {
                a = Double.parseDouble(tf1.getText());
                b = Double.parseDouble(tf2.getText());
            } catch (NumberFormatException ex) {
                lbkq.setText("Lỗi: Nhập số hợp lệ!");
            }
			
			if (dau.equals("/") && b == 0) {
                lbkq.setText("Lỗi: Không thể chia cho 0!");
            }
			
			//Gửi tới Server 
			out.println(a);
            out.println(b);
            out.println(dau);
            
            //Đọc từ Server 
            String result = in.readLine();
            lbkq.setText("Kết quả: " + result);
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
