package ontap;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import java.awt.event.ActionEvent;

public class MayTinh extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JLabel lblKtQu;
	char pheptoan = 0;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MayTinh frame = new MayTinh();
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
	public MayTinh() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 315, 195);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Số a:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel.setBounds(37, 11, 41, 24);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 13));
		textField.setBounds(98, 12, 163, 23);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblSB = new JLabel("Số b:");
		lblSB.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblSB.setBounds(37, 46, 41, 24);
		contentPane.add(lblSB);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		textField_1.setColumns(10);
		textField_1.setBounds(98, 46, 163, 23);
		contentPane.add(textField_1);
		
		lblKtQu = new JLabel("Kết quả:   null");
		lblKtQu.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblKtQu.setBounds(37, 79, 235, 24);
		contentPane.add(lblKtQu);
		
		JButton btnNewButton = new JButton("+");
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnNewButton.setBounds(27, 114, 51, 31);
		contentPane.add(btnNewButton);
		btnNewButton.addActionListener(e-> pheptoan='+');;
		
		JButton btnNewButton_1 = new JButton("x");
		btnNewButton_1.addActionListener(e-> pheptoan='x');
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnNewButton_1.setBounds(125, 114, 51, 31);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("/");
		btnNewButton_2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnNewButton_2.setBounds(173, 114, 51, 31);
		contentPane.add(btnNewButton_2);
		btnNewButton_2.addActionListener(e-> pheptoan='/');
		
		JButton btnNewButton_3 = new JButton("=");
		btnNewButton_3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnNewButton_3.setBounds(223, 114, 51, 31);
		contentPane.add(btnNewButton_3);
		btnNewButton_3.addActionListener(new AbstractAction() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				tinh();
			}
		});
		
		JButton btnNewButton_4 = new JButton("-");
		btnNewButton_4.addActionListener(e-> pheptoan='-');
		btnNewButton_4.setFont(new Font("Tahoma", Font.PLAIN, 13));
		btnNewButton_4.setBounds(76, 114, 51, 31);
		contentPane.add(btnNewButton_4);
	}
	
	public void tinh() {
		String Stra=textField.getText();
		String Strb=textField_1.getText();
		double ketqua=0;
		if(Stra.isEmpty()||Strb.isEmpty()) {
			JOptionPane.showMessageDialog(contentPane, "Vui lòng nhập đủ 2 số");
			return;
		}
		double a=Double.parseDouble(Stra);
		double b=Double.parseDouble(Strb);
		switch (pheptoan){
		case '+': ketqua=a+b;break;
		case'-':ketqua=a-b;break;
		case'x':ketqua=a*b;break;
		case'/':
			if(b!=0) ketqua=a/b;
			else JOptionPane.showMessageDialog(contentPane, "b phải khác 0");
			break;
		default:
            JOptionPane.showMessageDialog(contentPane, "Vui lòng chọn phép toán trước khi tính!");
            return;	
		}
		lblKtQu.setText("Kết quả:  "+ketqua);
	}
}
