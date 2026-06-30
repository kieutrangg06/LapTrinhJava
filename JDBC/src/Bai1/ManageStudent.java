package Bai1;

import java.awt.EventQueue;
import java.awt.Font;
import java.sql.ResultSet;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ManageStudent extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfID;
	private JTextField tfName;
	private JTable tbSinhVien;
	private DefaultTableModel tableModel;
	private ConnectDB db;
	private JComboBox cbDepartment;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ManageStudent frame = new ManageStudent();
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
	public ManageStudent() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 661, 255);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		db = new ConnectDB();
		
		JLabel lbTitle = new JLabel("STUDENT MANAGEMENT");
		lbTitle.setForeground(Color.BLUE);
		lbTitle.setFont(new Font("Arial", Font.BOLD, 17));
		lbTitle.setBounds(187, 0, 207, 35);
		contentPane.add(lbTitle);
		
		JLabel lbID = new JLabel("StuID");
		lbID.setFont(new Font("Arial", Font.PLAIN, 12));
		lbID.setBounds(10, 57, 46, 14);
		contentPane.add(lbID);
		
		JLabel lbName = new JLabel("Name");
		lbName.setFont(new Font("Arial", Font.PLAIN, 12));
		lbName.setBounds(10, 80, 46, 14);
		contentPane.add(lbName);
		
		JLabel lbDepartment = new JLabel("Department");
		lbDepartment.setFont(new Font("Arial", Font.PLAIN, 12));
		lbDepartment.setBounds(10, 105, 65, 14);
		contentPane.add(lbDepartment);
		
		tfID = new JTextField();
		tfID.setFont(new Font("Arial", Font.PLAIN, 13));
		tfID.setBounds(102, 54, 160, 20);
		contentPane.add(tfID);
		tfID.setColumns(10);
		
		tfName = new JTextField();
		tfName.setFont(new Font("Arial", Font.PLAIN, 13));
		tfName.setColumns(10);
		tfName.setBounds(102, 77, 160, 20);
		contentPane.add(tfName);
		
		JButton btnAdd = new JButton("Add");
		btnAdd.setFont(new Font("Arial", Font.PLAIN, 12));
		btnAdd.setBounds(10, 142, 89, 23);
		btnAdd.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				add();
			}
		});
		contentPane.add(btnAdd);
		
		JButton btnDelete = new JButton("Delete");
		btnDelete.setFont(new Font("Arial", Font.PLAIN, 12));
		btnDelete.setBounds(99, 142, 89, 23);
		btnDelete.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				delete();
			}
		});
		contentPane.add(btnDelete);
		
		JButton btnEdit = new JButton("Edit");
		btnEdit.setFont(new Font("Arial", Font.PLAIN, 12));
		btnEdit.setBounds(188, 142, 89, 23);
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
		btnSearch.setBounds(10, 171, 89, 23);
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
		btnClear.setBounds(99, 171, 89, 23);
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
		btnCancel.setBounds(188, 171, 89, 23);
		btnCancel.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				System.exit(0);
			}
		});
		contentPane.add(btnCancel);
		
		tableModel = new DefaultTableModel(new String[]{"StuID", "Name", "Department"}, 0);
		tbSinhVien = new JTable(tableModel);
				
		JScrollPane scrollPane = new JScrollPane(tbSinhVien);
		scrollPane.setBounds(285, 37, 350, 168);
		contentPane.add(scrollPane);
		
		cbDepartment = new JComboBox();
		cbDepartment.setBounds(102, 101, 160, 22);
		contentPane.add(cbDepartment);
		
		tbSinhVien.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			
			@Override
			public void valueChanged(ListSelectionEvent e) {
				// TODO Auto-generated method stub
			    if (tbSinhVien.getSelectedRow() >= 0) {
			        String id = tableModel.getValueAt(tbSinhVien.getSelectedRow(), 0).toString();
			        String name = tableModel.getValueAt(tbSinhVien.getSelectedRow(), 1).toString();
			        String deptName = tableModel.getValueAt(tbSinhVien.getSelectedRow(), 2).toString();

			        tfID.setText(id);
			        tfName.setText(name);

			        for (int i = 0; i < cbDepartment.getItemCount(); i++) {
			            String item = cbDepartment.getItemAt(i).toString();
			            if (item.endsWith(" - " + deptName)) {
			                cbDepartment.setSelectedIndex(i);
			                break;
			            }
			        }
			    }
			}
		});

		
		loadTable();
		loadDepartment();
	}
	
	public void loadTable() {
	    tableModel.setRowCount(0);
	    try {
	        ResultSet rs = db.getData("SELECT MaSV, HoTen, TenKhoa FROM SINHVIEN s JOIN KHOA k ON s.MaKhoa = k.MaKhoa");
	        while (rs.next()) {
	            String id = rs.getString("MaSV");
	            String name = rs.getString("HoTen");
	            String khoa = rs.getString("TenKhoa");
	            tableModel.addRow(new Object[]{id, name, khoa});
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void loadDepartment() {
		try {
		    ResultSet rs = db.getData("SELECT * FROM khoa");
		    while (rs.next()) {
		        String makhoa = rs.getString("MaKhoa");
		        String tenkhoa = rs.getString("TenKhoa");
		        cbDepartment.addItem(makhoa + " - " + tenkhoa);
		    }
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}

	public void add() {
		String id = tfID.getText();
	    String name = tfName.getText();
	    String dept = cbDepartment.getSelectedItem().toString().split(" - ")[0]; // MaKhoa

	    String sql = "INSERT INTO SINHVIEN VALUES('" + id + "', '" + name + "', '" + dept + "')";
	    int result = new ConnectDB().act(sql);
	    if (result > 0) {
	        loadTable();
	        JOptionPane.showMessageDialog(null, "Thêm thành công!");
	    }
	}
	
	public void delete() {
		String id = tfID.getText();
	    String sql = "DELETE FROM SINHVIEN WHERE MaSV='" + id + "'";
	    int result = new ConnectDB().act(sql);
	    if (result > 0) {
	        loadTable();
	        JOptionPane.showMessageDialog(null, "Xóa thành công!");
	    }
	}
	
	public void edit() {
		String id = tfID.getText();
	    String name = tfName.getText();
	    String dept = cbDepartment.getSelectedItem().toString().split(" - ")[0];
	    String sql = "UPDATE SINHVIEN SET HoTen='" + name + "', MaKhoa='" + dept + "' WHERE MaSV='" + id + "'";
	    int result = new ConnectDB().act(sql);
	    if (result > 0) {
	        loadTable();
	        JOptionPane.showMessageDialog(null, "Cập nhật thành công!");
	    }
	}
	
	public void search() {
		String id = tfID.getText();
	    tableModel.setRowCount(0);
	    try {
	        ResultSet rs = new ConnectDB().getData("SELECT MaSV, HoTen, TenKhoa FROM SINHVIEN s JOIN KHOA k ON s.MaKhoa = k.MaKhoa WHERE MaSV='" + id + "'");
	        while (rs.next()) {
	            tableModel.addRow(new Object[]{
	                rs.getString("MaSV"),
	                rs.getString("HoTen"),
	                rs.getString("TenKhoa")
	            });
	        }
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	}
	
	public void clear() {
		tfID.setText("");
	    tfName.setText("");
	    cbDepartment.setSelectedIndex(0);
	    loadTable();
	}
}
