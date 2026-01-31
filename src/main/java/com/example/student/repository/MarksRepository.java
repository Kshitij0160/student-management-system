package com.example.student.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.student.model.Marks;
import com.example.student.model.Student;

public interface MarksRepository extends JpaRepository<Marks, Long> {
    List<Marks> findByStudent(Student student);
}

