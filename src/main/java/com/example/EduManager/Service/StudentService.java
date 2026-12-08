package com.example.EduManager.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.EduManager.Entity.Student;
import com.example.EduManager.Repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAllStudents(String keyword, String department) {
        if (department != null && !department.trim().isEmpty()) {
            return repo.findByDepartmentIgnoreCase(department.trim());
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            try {
                int roll = Integer.parseInt(keyword.trim());
                return repo.findById(roll).map(List::of).orElseGet(List::of);
            } catch (NumberFormatException e) {
                return repo.findByNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(keyword.trim(), keyword.trim());
            }
        }
        return repo.findAll();
    }

    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    public Student getStudentById(int rollno) {
        return repo.findById(rollno).orElse(null);
    }

    public void deleteStudent(int rollno) {
        repo.deleteById(rollno);
    }

    public boolean existsById(int rollno) {
        return repo.existsById(rollno);
    }

    public long getTotalStudents() {
        return repo.count();
    }

    public double getAverageCgpa() {
        Double avg = repo.getAverageCgpa();
        return avg != null ? Math.round(avg * 100.0) / 100.0 : 0.0;
    }

    public long getTotalDepartments() {
        Long count = repo.countDistinctDepartments();
        return count != null ? count : 0L;
    }

    public long getHonorsCount() {
        Long count = repo.countHonorsStudents();
        return count != null ? count : 0L;
    }
}