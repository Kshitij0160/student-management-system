package com.example.student.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.student.model.Marks;
import com.example.student.model.Student;
import com.example.student.repository.MarksRepository;
import com.example.student.repository.StudentRepository;



@Controller
@RequestMapping("/marks")
public class MarksController {

    private final MarksRepository marksRepository;
    private final StudentRepository studentRepository;

    public MarksController(MarksRepository marksRepository,
                           StudentRepository studentRepository) {
        this.marksRepository = marksRepository;
        this.studentRepository = studentRepository;
    }

    // Show Add Marks Form
    @GetMapping("/add/{studentId}")
    public String showAddMarksForm(@PathVariable Long studentId, Model model) {
        Student student = studentRepository.findById(studentId).orElse(null);

        Marks marks = new Marks();
        marks.setStudent(student);

        model.addAttribute("marks", marks);
        model.addAttribute("student", student);
        return "add-marks";
    }

    // Save Marks
@PostMapping("/save")
public String saveMarks(@ModelAttribute Marks marks,
                        @RequestParam Long studentId) {

    Student student = studentRepository.findById(studentId).orElse(null);
    marks.setStudent(student);

    marksRepository.save(marks);
    return "redirect:/";
}


}
