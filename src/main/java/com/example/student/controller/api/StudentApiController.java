package com.example.student.controller.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.student.model.Student;
import com.example.student.model.Marks;
import com.example.student.repository.StudentRepository;

import jakarta.validation.Valid;

import com.example.student.repository.MarksRepository;
import com.example.student.dto.StudentReport;


@RestController
@RequestMapping("/api/students")
public class StudentApiController {

    private final StudentRepository studentRepository;
    private final MarksRepository marksRepository;

    // ✅ CONSTRUCTOR MUST INITIALIZE BOTH
    public StudentApiController(StudentRepository studentRepository,
                                MarksRepository marksRepository) {
        this.studentRepository = studentRepository;
        this.marksRepository = marksRepository;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

   @GetMapping("/{id}")
public ResponseEntity<Student> getStudentById(@PathVariable Long id) {

    return studentRepository.findById(id)
            .map(student -> ResponseEntity.ok(student))   // 200
            .orElse(ResponseEntity.notFound().build());   // 404
}


 @PostMapping
public ResponseEntity<Student> createStudent(
        @Valid @RequestBody Student student) {

    Student saved = studentRepository.save(student);
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}



   @GetMapping("/{id}/report")
public ResponseEntity<StudentReport> getStudentReport(@PathVariable Long id) {

    Student student = studentRepository.findById(id).orElse(null);

    if (student == null) {
        return ResponseEntity.notFound().build(); // 404
    }

    List<Marks> marksList = marksRepository.findByStudent(student);

    int total = 0;
    for (Marks m : marksList) {
        total += m.getMarks();
    }

    double average = marksList.isEmpty() ? 0 : (double) total / marksList.size();

    String grade;
    if (average >= 75) grade = "A";
    else if (average >= 60) grade = "B";
    else if (average >= 40) grade = "C";
    else grade = "Fail";

    StudentReport report =
            new StudentReport(student, marksList, total, average, grade);

    return ResponseEntity.ok(report); // 200
}

}
