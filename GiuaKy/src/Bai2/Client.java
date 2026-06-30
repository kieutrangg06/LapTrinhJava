package Bai2;

import java.awt.EventQueue;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Client extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel jf;
	private JLabel lbTime;
	int port=1234;
	private DatagramSocket socket; 
	private int clientPort;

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
		setBounds(100, 100, 208, 103);
		jf = new JPanel();
		jf.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(jf);
		jf.setLayout(null);
		
		lbTime = new JLabel("00:00:00");
		lbTime.setFont(new Font("Tahoma", Font.BOLD, 40));
		lbTime.setBounds(0, 0, 192, 65);
		jf.add(lbTime);
		
		receiveTime();
		
		addWindowListener(new WindowAdapter() {
		    public void windowClosing(WindowEvent e) {
		        sendExitSignal();
		    }
		});
	}
	
	private void receiveTime() {
        new Thread(new Runnable() {
			
			@Override
			public void run() {
				// TODO Auto-generated method stub
				try {
					socket = new DatagramSocket();
					clientPort = socket.getLocalPort(); 
					
	                InetAddress serverAddress = InetAddress.getByName("localhost");
	                
	                String hello = "Hello Server!";
	                byte[] helloData = hello.getBytes();
	                DatagramPacket helloPacket = new DatagramPacket(helloData, helloData.length, serverAddress, port);
	                socket.send(helloPacket);

	                byte[] buffer = new byte[1024];
	                DatagramPacket receivePacket = new DatagramPacket(buffer, buffer.length);

	                while (true) {
	                    socket.receive(receivePacket);
	                    String time = new String(receivePacket.getData(), 0, receivePacket.getLength());
	                    lbTime.setText(time);
	                }

	            } catch (Exception e) {
	                e.printStackTrace();
	            }
			}
		}).start();
    }
	
	private void sendExitSignal() {
	    try {
	        InetAddress serverAddress = InetAddress.getByName("localhost");
	        byte[] exitData = "Exit".getBytes();
	        DatagramPacket exitPacket = new DatagramPacket(exitData, exitData.length, serverAddress, port);
	        socket.send(exitPacket); 
	        socket.close(); 
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

}
