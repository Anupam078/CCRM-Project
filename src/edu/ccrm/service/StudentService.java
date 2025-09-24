package edu.ccrm.service;
import edu.ccrm.domain.Student; 
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
public class StudentService {
    private List<Student> students = new ArrayList<>();
    public void addStudent(Student student) {
        this.students.add(student);
        System.out.println("Student added: " + student.getFullName());
    }
    public List<Student> getAllStudents() {
        return this.students;
    }
    public Student findStudentById(long id) {      
        for (Student student : this.students) {
            if (student.getId() == id) {
                return student; 
            }
        }
        return null; 
    }
    public List<Student> searchStudentsByName(String query) {
    return this.students.stream()
        .filter(student -> student.getFullName().toLowerCase().contains(query.toLowerCase()))
        .collect(Collectors.toList());
}
    public boolean updateStudent(long id, String newFullName, String newEmail) {
        Student studentToUpdate = findStudentById(id);
        if (studentToUpdate != null) {
            studentToUpdate.setFullName(newFullName); 
            studentToUpdate.setEmail(newEmail);       
            System.out.println("Student updated: " + studentToUpdate.getFullName());
            return true;
        }
        return false; 
    }
    public boolean deactivateStudent(long id) {
        Student studentToDeactivate = findStudentById(id);
        if (studentToDeactivate != null) {
            studentToDeactivate.setStatus("Inactive");
            System.out.println("Student deactivated: " + studentToDeactivate.getFullName());
            return true;
        }
        return false;
    }

    public void loadStudents(List<Student> students) {
        if (students != null) {
            this.students = new ArrayList<>(students);
        }
    }
}