package com.example.EduManager.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.example.EduManager.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findByNameContainingIgnoreCaseOrDepartmentContainingIgnoreCase(String name, String department);

    List<Student> findByDepartmentIgnoreCase(String department);

    @Query("SELECT COALESCE(AVG(s.cgpa), 0.0) FROM Student s")
    Double getAverageCgpa();

    @Query("SELECT COUNT(DISTINCT s.department) FROM Student s")
    Long countDistinctDepartments();

    @Query("SELECT COUNT(s) FROM Student s WHERE s.cgpa >= 8.5")
    Long countHonorsStudents();
}