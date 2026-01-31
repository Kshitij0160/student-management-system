package com.example.student.dto;

import java.util.List;

import com.example.student.model.Marks;
import com.example.student.model.Student;

public class StudentReport {

    private Student student;
    private List<Marks> marks;
    private int total;
    private double average;
    private String grade;

    public StudentReport(Student student, List<Marks> marks,
                         int total, double average, String grade) {
        this.student = student;
        this.marks = marks;
        this.total = total;
        this.average = average;
        this.grade = grade;
    }

    public Student getStudent() {
        return student;
    }

    public List<Marks> getMarks() {
        return marks;
    }

    public int getTotal() {
        return total;
    }

    public double getAverage() {
        return average;
    }

    public String getGrade() {
        return grade;
    }
}
