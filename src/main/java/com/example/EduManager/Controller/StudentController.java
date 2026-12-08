package com.example.EduManager.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.EduManager.Entity.Student;
import com.example.EduManager.Service.StudentService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Controller
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String homepage(Model model) {
        model.addAttribute("totalStudents", studentService.getTotalStudents());
        model.addAttribute("averageCgpa", studentService.getAverageCgpa());
        model.addAttribute("totalDepartments", studentService.getTotalDepartments());
        model.addAttribute("honorsCount", studentService.getHonorsCount());
        return "index";
    }

    @GetMapping("/forms")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "regis";
    }

    @PostMapping("/datainsert")
    public String registerStudent(@Valid @ModelAttribute("student") Student student,
                                  BindingResult result,
                                  RedirectAttributes redirectAttributes) {
        if (student.getRollno() != null && student.getRollno() > 0 && studentService.existsById(student.getRollno())) {
            result.rejectValue("rollno", "error.student", "Roll number already exists in database!");
        }
        if (result.hasErrors()) {
            return "regis";
        }
        studentService.saveStudent(student);
        redirectAttributes.addFlashAttribute("successMessage", "Student '" + student.getName() + "' registered successfully!");
        return "redirect:/show";
    }

    @GetMapping("/show")
    public String showData(@RequestParam(value = "keyword", required = false) String keyword,
                           @RequestParam(value = "department", required = false) String department,
                           Model model) {
        model.addAttribute("studentList", studentService.getAllStudents(keyword, department));
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedDepartment", department);
        return "show";
    }

    @GetMapping("/edit/{rollno}")
    public String showEditForm(@PathVariable("rollno") int rollno, Model model, RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentById(rollno);
        if (student == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Student with Roll No " + rollno + " not found!");
            return "redirect:/show";
        }
        model.addAttribute("student", student);
        return "update";
    }

    @PostMapping("/updateData")
    public String updateStudent(@Valid @ModelAttribute("student") Student student,
                                BindingResult result,
                                RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "update";
        }
        studentService.saveStudent(student);
        redirectAttributes.addFlashAttribute("successMessage", "Record updated for Roll No " + student.getRollno() + "!");
        return "redirect:/show";
    }

    @GetMapping("/delete/{rollno}")
    public String deleteStudent(@PathVariable("rollno") int rollno, RedirectAttributes redirectAttributes) {
        studentService.deleteStudent(rollno);
        redirectAttributes.addFlashAttribute("successMessage", "Student record #" + rollno + " removed.");
        return "redirect:/show";
    }

    @GetMapping("/delete-page")
    public String showDeletePage() {
        return "delete";
    }

    @PostMapping("/delete-by-id")
    public String deleteById(@RequestParam("rollNo") int rollNo, RedirectAttributes redirectAttributes) {
        if (!studentService.existsById(rollNo)) {
            redirectAttributes.addFlashAttribute("errorMessage", "No student found with Roll No " + rollNo + ".");
            return "redirect:/delete-page";
        }
        studentService.deleteStudent(rollNo);
        redirectAttributes.addFlashAttribute("successMessage", "Student record #" + rollNo + " permanently deleted.");
        return "redirect:/show";
    }

    @GetMapping("/export/csv")
    public void exportToCsv(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=edumanager_students.csv");

        List<Student> students = studentService.getAllStudents(null, null);
        PrintWriter writer = response.getWriter();
        writer.println("Roll No,Full Name,Email,Department,Age,CGPA");

        for (Student s : students) {
            writer.printf("%d,\"%s\",\"%s\",\"%s\",%d,%.2f%n",
                    s.getRollno(), s.getName(), s.getEmail(), s.getDepartment(), s.getAge(), s.getCgpa());
        }
        writer.flush();
    }
}