package com.example.osms.controller;

import com.example.osms.dao.StudentRepository;
import com.example.osms.dao.CourseRepository;
import com.example.osms.model.Student;
import com.example.osms.model.Course;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class StudentController {

    private final StudentRepository studentRepo;
    private final CourseRepository courseRepo;

    public StudentController(StudentRepository studentRepo, CourseRepository courseRepo) {
        this.studentRepo = studentRepo;
        this.courseRepo = courseRepo;
    }

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student s) {
        return studentRepo.save(s);
    }

    @PutMapping("/students/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student updated) {
        Student s = studentRepo.findById(id).orElseThrow();
        s.setName(updated.getName());
        s.setCourse(updated.getCourse());
        return studentRepo.save(s);
    }

    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable Long id) {
        studentRepo.deleteById(id);
    }

    @GetMapping("/courses")
    public List<Course> getCourses() {
        return courseRepo.findAll();
    }

    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course c) {
        return courseRepo.save(c);
    }
}
