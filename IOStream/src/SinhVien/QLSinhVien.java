package SinhVien;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;

public class QLSinhVien extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfID;
	private JTextField tfName;
	private JTextField tfAdd;
	private JTable tbSinhVien;
	private DefaultTableModel tableModel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					QLSinhVien frame = new QLSinhVien();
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
	public QLSinhVien() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 453, 271);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbTitle = new JLabel("STUDENT MANAGEMENT");
		lbTitle.setForeground(Color.BLUE);
		lbTitle.setFont(new Font("Arial", Font.BOLD, 17));
		lbTitle.setBounds(102, 11, 207, 35);
		contentPane.add(lbTitle);
		
		JLabel lbID = new JLabel("StuID");
		lbID.setFont(new Font("Arial", Font.PLAIN, 12));
		lbID.setBounds(10, 57, 46, 14);
		contentPane.add(lbID);
		
		JLabel lbName = new JLabel("Name");
		lbName.setFont(new Font("Arial", Font.PLAIN, 12));
		lbName.setBounds(10, 80, 46, 14);
		contentPane.add(lbName);
		
		JLabel lblNewLabel = new JLabel("Address");
		lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 12));
		lblNewLabel.setBounds(10, 105, 46, 14);
		contentPane.add(lblNewLabel);
		
		tfID = new JTextField();
		tfID.setFont(new Font("Arial", Font.PLAIN, 13));
		tfID.setBounds(102, 54, 86, 20);
		contentPane.add(tfID);
		tfID.setColumns(10);
		
		tfName = new JTextField();
		tfName.setFont(new Font("Arial", Font.PLAIN, 13));
		tfName.setColumns(10);
		tfName.setBounds(102, 77, 86, 20);
		contentPane.add(tfName);
		
		tfAdd = new JTextField();
		tfAdd.setFont(new Font("Arial", Font.PLAIN, 13));
		tfAdd.setColumns(10);
		tfAdd.setBounds(102, 102, 86, 20);
		contentPane.add(tfAdd);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.setFont(new Font("Arial", Font.PLAIN, 12));
		btnAdd.setBounds(10, 142, 89, 23);
		contentPane.add(btnAdd);
		btnAdd.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				add();
			}
		});
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.setFont(new Font("Arial", Font.PLAIN, 12));
		btnDelete.setBounds(99, 142, 89, 23);
		contentPane.add(btnDelete);
		btnDelete.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				delete();
			}
		});
		
		JButton btnEdit = new JButton("Edit");
		btnEdit.setFont(new Font("Arial", Font.PLAIN, 12));
		btnEdit.setBounds(10, 169, 89, 23);
		btnEdit.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				edit();
			}
		});
		contentPane.add(btnEdit);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.setFont(new Font("Arial", Font.PLAIN, 12));
		btnSearch.setBounds(99, 169, 89, 23);
		btnSearch.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				search();
			}
		});
		contentPane.add(btnSearch);
		
		JButton btnClear = new JButton("Clear");
		btnClear.setFont(new Font("Arial", Font.PLAIN, 12));
		btnClear.setBounds(10, 195, 89, 23);
		btnClear.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				clear();
			}
		});
		contentPane.add(btnClear);
		
		JButton btnCancel = new JButton("Cancel");
		btnCancel.setFont(new Font("Arial", Font.PLAIN, 12));
		btnCancel.setBounds(99, 195, 89, 23);
		btnCancel.addActionListener( new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				cancel();
			}
		});
		contentPane.add(btnCancel);
		
		tableModel = new DefaultTableModel(new String[]{"StuID", "Name", "Address"}, 0);
		tbSinhVien = new JTable(tableModel);
				
		JScrollPane scrollPane = new JScrollPane(tbSinhVien);
		scrollPane.setBounds(198, 50, 229, 168);
		contentPane.add(scrollPane);
		
		load();
		
//		tableModel = new DefaultTableModel(new String[]{"StuID", "Name", "Address"}, 0);
//		tbSinhVien = new JTable(tableModel);
//		tbSinhVien.setBounds(220, 50, 250, 150);
//		contentPane.add(tbSinhVien);
		
	}
	
	public void load() {
		File file=new File("src\\sinhvien.txt");
		if (!file.exists()) {
			try {
				file.createNewFile();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	    tableModel.setRowCount(0); // Xóa toàn bộ dữ liệu cũ trên bảng
	    
		try (BufferedReader br = new BufferedReader(new FileReader(file))) {
			String line;
            while ((line = br.readLine()) != null) { //Đọc từng dòng trong file.
                String[] data = line.split(";");//Chia dòng thành một mảng data[] bằng cách tách chuỗi dựa trên dấu ;.
                tableModel.addRow(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	
	public void add() {
		 String id = tfID.getText().trim();
	     String name = tfName.getText().trim();
	     String address = tfAdd.getText().trim();

	        if (id.isEmpty() || name.isEmpty() || address.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Please fill all fields.");
	            return;
	        }

	        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src\\sinhvien.txt", true))) {// bật chế độ ghi nối tiếp (append mode)
	            bw.write(id + ";" + name + ";" + address);
	            bw.newLine();
	            bw.flush();  // Đảm bảo dữ liệu được ghi ngay lập tức
	            load();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	        tfID.setText("");
		    tfName.setText("");
		    tfAdd.setText("");

		    JOptionPane.showMessageDialog(this, "Student added successfully!");
	}
	
	public void delete() {
	    int selectedRow = tbSinhVien.getSelectedRow();
	    if (selectedRow == -1) {
	        JOptionPane.showMessageDialog(this, "Please select a student to delete.");
	        return;
	    }

	    String idToDelete = tableModel.getValueAt(selectedRow, 0).toString();

	    tableModel.removeRow(selectedRow);// Xóa dữ liệu khỏi bảng

	    // Ghi lại danh sách vào file
	    try (BufferedWriter bw = new BufferedWriter(new FileWriter("src\\sinhvien.txt"))) {
	        for (int i = 0; i < tableModel.getRowCount(); i++) {
	            bw.write(tableModel.getValueAt(i, 0) + ";" + 
	                     tableModel.getValueAt(i, 1) + ";" + 
	                     tableModel.getValueAt(i, 2));
	            bw.newLine();
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    JOptionPane.showMessageDialog(this, "Deleted student with ID: " + idToDelete);
	}
	
	public void edit() {
	    int selectedRow = tbSinhVien.getSelectedRow();
	    if (selectedRow == -1) {
	        JOptionPane.showMessageDialog(this, "Please select a student to edit.");
	        return;
	    }

	    // Lấy dữ liệu cũ từ bảng
	    String oldID = tableModel.getValueAt(selectedRow, 0).toString();
	    String oldName = tableModel.getValueAt(selectedRow, 1).toString();
	    String oldAddress = tableModel.getValueAt(selectedRow, 2).toString();

	    // Nếu ô nhập trống thì giữ nguyên dữ liệu cũ
	    String newID = tfID.getText().trim().isEmpty() ? oldID : tfID.getText().trim();
	    String newName = tfName.getText().trim().isEmpty() ? oldName : tfName.getText().trim();
	    String newAddress = tfAdd.getText().trim().isEmpty() ? oldAddress : tfAdd.getText().trim();

	    // Cập nhật bảng
	    tableModel.setValueAt(newID, selectedRow, 0);
	    tableModel.setValueAt(newName, selectedRow, 1);
	    tableModel.setValueAt(newAddress, selectedRow, 2);

	    // Cập nhật file dữ liệu
	    try (BufferedWriter bw = new BufferedWriter(new FileWriter("src\\sinhvien.txt"))) {
	        for (int i = 0; i < tableModel.getRowCount(); i++) {
	            bw.write(tableModel.getValueAt(i, 0) + ";" +
	                     tableModel.getValueAt(i, 1) + ";" +
	                     tableModel.getValueAt(i, 2));
	            bw.newLine();
	        }
	    } catch (IOException ex) {
	        ex.printStackTrace();
	    }

	    JOptionPane.showMessageDialog(this, "Student information updated successfully!");
	}
	
	public void search() {
	    String idToSearch = tfID.getText().trim(); 
	    if (idToSearch.isEmpty()) {
	        JOptionPane.showMessageDialog(this, "Please enter Student ID to search.");
	        return;
	    }

	    DefaultTableModel tempModel = new DefaultTableModel(new String[]{"StuID", "Name", "Address"}, 0);
	    boolean found = false;

	    try (BufferedReader br = new BufferedReader(new FileReader("src\\sinhvien.txt"))) {
	        String line;
	        while ((line = br.readLine()) != null) {
	            String[] data = line.split(";");
	            if (data[0].equalsIgnoreCase(idToSearch)) {
	                tempModel.addRow(data);
	                found = true;
	            }
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    tbSinhVien.setModel(tempModel); // Cập nhật bảng với dữ liệu mới

	    if (!found) {
	        JOptionPane.showMessageDialog(this, "No student found with ID: " + idToSearch);
	    }
	}
	
	public void clear() {
//		tfID.setText("");
//	    tfName.setText("");
//	    tfAdd.setText("");
	    
	    int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete all students?", "Confirm", JOptionPane.YES_NO_OPTION);
	    if (confirm == JOptionPane.YES_OPTION) {
	        tableModel.setRowCount(0); // Xóa toàn bộ dữ liệu trên bảng

	        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src\\sinhvien.txt", false))) {
	            // Ghi file với chế độ 'false' để xóa hết dữ liệu cũ
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        JOptionPane.showMessageDialog(this, "All students have been deleted.");
	    }
	}
	
	public void cancel() {
	    int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
	    if (confirm == JOptionPane.YES_OPTION) {
	        System.exit(0);
	    }
	}
}
