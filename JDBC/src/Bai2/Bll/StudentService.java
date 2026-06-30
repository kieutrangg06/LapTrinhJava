package Bai2.Bll;

import Bai2.Dao.StudentDAO;
import Bai2.Model.Student;
import Bai2.Model.Department;

import java.util.List;

public class StudentService {
    private StudentDAO dao = new StudentDAO();

    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    public List<Department> getAllDepartments() {
        return dao.getAllDepartments();
    }

    public boolean addStudent(Student s) {
        return dao.addStudent(s);
    }

    public boolean deleteStudent(String id) {
        return dao.deleteStudent(id);
    }

    public boolean updateStudent(Student s) {
        return dao.updateStudent(s);
    }

    public Student findStudent(String id) {
        return dao.findStudent(id);
    }
    
    public List<Student> searchStudentsByName(String keyword) {
        return dao.searchStudentsByName(keyword);
    }

}
