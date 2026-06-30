package Bai2.Gui;

import java.awt.EventQueue;
import java.awt.Font;
import java.sql.ResultSet;
import java.util.List;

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

import Bai2.Bll.StudentService;
import Bai2.Model.Department;
import Bai2.Model.Student;

import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ManageStudent extends JFrame {
	private StudentService service = new StudentService();
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfID;
	private JTextField tfName;
	private JTable tbSinhVien;
	private DefaultTableModel tableModel;
	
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
		
		loadDepartment();
	    loadTable();
	}
	
	public void clear() {
		tfID.setText("");
	    tfName.setText("");
	    cbDepartment.setSelectedIndex(0);
	}
	
	public void loadDepartment() {
	    cbDepartment.removeAllItems();
	    List<Department> list = service.getAllDepartments();
	    for (Department d : list) {
	        cbDepartment.addItem(d.toString()); // định dạng: MaKhoa - TenKhoa
	    }
	}
	
	public void loadTable() {
	    tableModel.setRowCount(0);
	    List<Student> list = service.getAllStudents();
	    for (Student s : list) {
	        tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getDepartmentName()});
	    }
	}

	public void add() {
		String id = tfID.getText();
        String name = tfName.getText();
        String dept = cbDepartment.getSelectedItem().toString(); // mã - tên
        String deptId = dept.split(" - ")[0];
        
        Student s = new Student(id, name, deptId, "");
        if (service.addStudent(s)) {
            JOptionPane.showMessageDialog(null, "Added successfully");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(null, "Failed to add");
        }
	}
	
	public void delete() {
		String id = tfID.getText();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please enter student ID to delete.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "Are you sure to delete?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (service.deleteStudent(id)) {
                JOptionPane.showMessageDialog(null, "Deleted successfully");
                loadTable();
                clear();
            } else {
                JOptionPane.showMessageDialog(null, "Delete failed or student not found");
            }
        }
	}
	
	public void edit() {
		String id = tfID.getText();
        String name = tfName.getText();
        String dept = cbDepartment.getSelectedItem().toString();
        String deptId = dept.split(" - ")[0];

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all fields to edit.");
            return;
        }

        Student s = new Student(id, name, deptId, "");
        if (service.updateStudent(s)) {
            JOptionPane.showMessageDialog(null, "Updated successfully");
            loadTable();
        } else {
            JOptionPane.showMessageDialog(null, "Update failed");
        }
	}
	
	public void search() {
		 String keyword = tfName.getText();
		if (keyword.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter name to search.");
            return;
        }

        List<Student> results = service.searchStudentsByName(keyword);
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No student found with name: " + keyword);
        } else {
            tableModel.setRowCount(0);
            for (Student s : results) {
                tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getDepartmentName()});
            }
        }
	}
}
