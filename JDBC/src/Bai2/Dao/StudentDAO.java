package Bai2.Dao;

import Bai2.Model.Student;
import Bai2.Model.Department;

import java.sql.*;
import java.util.*;

public class StudentDAO {
    private ConnectDB db = new ConnectDB();

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        ResultSet rs = db.getData("SELECT MaSV, HoTen, s.MaKhoa, TenKhoa FROM SINHVIEN s JOIN KHOA k ON s.MaKhoa = k.MaKhoa");
        try {
            while (rs.next()) {
                list.add(new Student(
                    rs.getString("MaSV"),
                    rs.getString("HoTen"),
                    rs.getString("MaKhoa"),
                    rs.getString("TenKhoa")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Department> getAllDepartments() {
        List<Department> list = new ArrayList<>();
        ResultSet rs = db.getData("SELECT * FROM KHOA");
        try {
            while (rs.next()) {
                list.add(new Department(rs.getString("MaKhoa"), rs.getString("TenKhoa")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean addStudent(Student s) {
        String sql = "INSERT INTO SINHVIEN VALUES('" + s.getId() + "', '" + s.getName() + "', '" + s.getDepartmentId() + "')";
        return db.act(sql) > 0;
    }

    public boolean deleteStudent(String id) {
        return db.act("DELETE FROM SINHVIEN WHERE MaSV='" + id + "'") > 0;
    }

    public boolean updateStudent(Student s) {
        String sql = "UPDATE SINHVIEN SET HoTen='" + s.getName() + "', MaKhoa='" + s.getDepartmentId() + "' WHERE MaSV='" + s.getId() + "'";
        return db.act(sql) > 0;
    }

    public Student findStudent(String id) {
        ResultSet rs = db.getData("SELECT MaSV, HoTen, s.MaKhoa, TenKhoa FROM SINHVIEN s JOIN KHOA k ON s.MaKhoa = k.MaKhoa WHERE MaSV='" + id + "'");
        try {
            if (rs.next()) {
                return new Student(
                    rs.getString("MaSV"),
                    rs.getString("HoTen"),
                    rs.getString("MaKhoa"),
                    rs.getString("TenKhoa")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Student> searchStudentsByName(String keyword) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT MaSV, HoTen, s.MaKhoa, TenKhoa FROM SINHVIEN s JOIN KHOA k ON s.MaKhoa = k.MaKhoa "
                   + "WHERE HoTen LIKE ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                    rs.getString("MaSV"),
                    rs.getString("HoTen"),
                    rs.getString("MaKhoa"),
                    rs.getString("TenKhoa")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
