package SinhVien;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.swing.JOptionPane;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JButton;
import javax.swing.table.DefaultTableModel;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

public class Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tfID;
	private JTextField tfName;
	private JTextField tfAdd;
	private JTable tbSinhVien;
	private DefaultTableModel tableModel;
	private List<SinhVien> listSV = new ArrayList<>();
    private final String FILE_PATH = "sinhvien.xml";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Main frame = new Main();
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
	public Main() {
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
        
        loadFromXML();
	}
	

    private void add() {
        String id = tfID.getText();
        String name = tfName.getText();
        String address = tfAdd.getText();

        if (id.isEmpty() || name.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin.");
            return;
        }

        SinhVien sv = new SinhVien(id, name, address);
        listSV.add(sv);
        tableModel.addRow(new Object[]{id, name, address});
        saveToXML();
    }

    private void delete() {
        int selectedRow = tbSinhVien.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Chọn sinh viên cần xóa.");
            return;
        }

        listSV.remove(selectedRow);
        tableModel.removeRow(selectedRow);
        saveToXML();
    }

    private void edit() {
        int selectedRow = tbSinhVien.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Chọn sinh viên cần sửa.");
            return;
        }

        String id = tfID.getText();
        String name = tfName.getText();
        String address = tfAdd.getText();

        SinhVien sv = new SinhVien(id, name, address);
        listSV.set(selectedRow, sv);

        tableModel.setValueAt(id, selectedRow, 0);
        tableModel.setValueAt(name, selectedRow, 1);
        tableModel.setValueAt(address, selectedRow, 2);
        saveToXML();
    }

    private void search() {
        String id = tfID.getText();
        for (int i = 0; i < listSV.size(); i++) {
            if (listSV.get(i).getId().equals(id)) {
                tfName.setText(listSV.get(i).getName());
                tfAdd.setText(listSV.get(i).getAddress());
                tbSinhVien.setRowSelectionInterval(i, i);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Không tìm thấy sinh viên.");
    }

    private void clear() {
        tfID.setText("");
        tfName.setText("");
        tfAdd.setText("");
        tbSinhVien.clearSelection();
    }

    private void cancel() {
        int confirm = JOptionPane.showConfirmDialog(this, "Thoát chương trình?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void saveToXML() {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = (Document) builder.newDocument();

            Element root = doc.createElement("sinhviens");
            doc.appendChild(root);

            for (SinhVien sv : listSV) {
                Element svElement = doc.createElement("sinhvien");

                Element id = doc.createElement("id");
                id.setTextContent(sv.getId());

                Element name = doc.createElement("name");
                name.setTextContent(sv.getName());

                Element address = doc.createElement("address");
                address.setTextContent(sv.getAddress());

                svElement.appendChild(id);
                svElement.appendChild(name);
                svElement.appendChild(address);

                root.appendChild(svElement);
            }

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(FILE_PATH));
            transformer.transform(source, result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadFromXML() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return;

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList nodeList = doc.getElementsByTagName("sinhvien");
            listSV.clear();
            tableModel.setRowCount(0);

            for (int i = 0; i < nodeList.getLength(); i++) {
                Element e = (Element) nodeList.item(i);
                String id = e.getElementsByTagName("id").item(0).getTextContent();
                String name = e.getElementsByTagName("name").item(0).getTextContent();
                String address = e.getElementsByTagName("address").item(0).getTextContent();

                SinhVien sv = new SinhVien(id, name, address);
                listSV.add(sv);
                tableModel.addRow(new Object[]{id, name, address});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
