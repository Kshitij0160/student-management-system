package com.example.student.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.student.model.Student;
import com.example.student.model.Marks;
import com.example.student.repository.StudentRepository;
import com.example.student.repository.MarksRepository;

@Controller
public class StudentController {

    // 🔹 REPOSITORIES (FIELDS)
    private final StudentRepository repository;
    private final MarksRepository marksRepository;

    // 🔹 CONSTRUCTOR (PUT YOUR CODE HERE)
    public StudentController(StudentRepository repository,
                             MarksRepository marksRepository) {
        this.repository = repository;
        this.marksRepository = marksRepository;
    }

    // 🔹 LIST STUDENTS
    @GetMapping("/")
    public String listStudents(Model model) {
        model.addAttribute("students", repository.findAll());
        return "students";
    }

    // 🔹 ADD STUDENT FORM
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    // 🔹 SAVE STUDENT
    @PostMapping("/save")
public String saveStudent(Student student) {
    repository.save(student);
    return "redirect:/";
}


    // 🔹 EDIT STUDENT
@GetMapping("/edit/{id}")
public String editStudent(@PathVariable Long id, Model model) {
    model.addAttribute("student",
            repository.findById(id).orElse(null));
    return "add-student";
}



    // 🔹 DELETE STUDENT
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }

    // 🔹 REPORT PAGE
    @GetMapping("/report/{id}")
    public String showReport(@PathVariable Long id, Model model) {

        Student student = repository.findById(id).orElse(null);
        List<Marks> marksList = marksRepository.findByStudent(student);

        int total = 0;
        for (Marks m : marksList) {
            total += m.getMarks();
        }

        double average = marksList.isEmpty()
                ? 0
                : (double) total / marksList.size();

        String grade = calculateGrade(average);

        model.addAttribute("student", student);
        model.addAttribute("marksList", marksList);
        model.addAttribute("total", total);
        model.addAttribute("average", average);
        model.addAttribute("grade", grade);

        return "report";
    }

    // 🔹 GRADE LOGIC
    private String calculateGrade(double avg) {
        if (avg >= 75) return "A";
        if (avg >= 60) return "B";
        if (avg >= 40) return "C";
        return "Fail";
    }
}
