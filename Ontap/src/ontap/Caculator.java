package ontap;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Caculator extends JFrame {
    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;
    private String input = ""; 
    private double num1, num2, result;
    private char operator;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Caculator frame = new Caculator();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Caculator() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 215, 300);
        contentPane = new JPanel();
        setContentPane(contentPane);
        contentPane.setLayout(null);

        textField = new JTextField();
        textField.setBounds(10, 10, 180, 40);
        textField.setFont(new Font("Tahoma", Font.PLAIN, 16));
        textField.setHorizontalAlignment(SwingConstants.RIGHT);
        contentPane.add(textField);

        JPanel panel = new JPanel();
        panel.setBounds(10, 60, 180, 190);
        contentPane.add(panel);
        panel.setLayout(null);

        String[] buttons = {"7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", ".", "=", "+"};
        int x = 0, y = 0;

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Tahoma", Font.PLAIN, 13));
            btn.setBounds(x * 45, y * 45, 45, 45);
            panel.add(btn);

            btn.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    handleButtonClick(text);
                }
            });

            x++;
            if (x > 3) {
                x = 0;
                y++;
            }
        }
    }

    private void handleButtonClick(String text) {
        if (text.matches("[0-9.]")) {//kiểm tra xem text có phải là số (0-9) hoặc dấu chấm . hay không.Dấu [] trong regex nghĩa là chọn một trong các ký tự bên trong.
            input += text; 
            textField.setText(input);
        } else if (text.matches("[+\\-*/]")) {//Dấu \\ để ngăn + và - 
            if (!input.isEmpty()) {
                num1 = Double.parseDouble(input);
                operator = text.charAt(0);//Giúp chuyển từ kiểu String sang char để gán vào biến operator.Được dùng để lưu dấu phép toán (+, -, , /) mà người dùng chọn.
                input = ""; // Xóa dữ liệu nhập vào
            }
        } else if (text.equals("=")) {
            if (!input.isEmpty()) {
                num2 = Double.parseDouble(input);
                calculateResult();
            }
        }
    }

    private void calculateResult() {
        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    JOptionPane.showMessageDialog(this, "Lỗi: Chia cho 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                break;
        }
        textField.setText(String.valueOf(result));
        input = ""; 
    }
}
