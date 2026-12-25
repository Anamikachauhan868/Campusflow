package com.campusflow;

import jakarta.validation.Valid;
import java.util.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ApiController {
    private final StudentRepository students;
    private final CourseRepository courses;
    private final DepartmentRepository departments;
    private final EnrollmentRepository enrollments;

    public ApiController(StudentRepository s, CourseRepository c, DepartmentRepository d, EnrollmentRepository e) {
        students = s; courses = c; departments = d; enrollments = e;
    }

    @GetMapping("/dashboard")
    public Map<String, Long> dashboard() {
        return Map.of("students", students.count(), "courses", courses.count(),
                "enrollments", enrollments.count(), "departments", departments.count());
    }

    @GetMapping("/departments") public List<Department> departments() { return departments.findAll(); }
    @GetMapping("/students") public List<Student> students() { return students.findAll(); }
    @GetMapping("/courses") public List<Course> courses() { return courses.findAll(); }
    @GetMapping("/enrollments") public List<Enrollment> enrollments() { return enrollments.findAll(); }

    @PostMapping("/students") public Student add(@Valid @RequestBody Student s) {
        s.id = null;
        if (s.profile != null) s.profile.id = null;
        return students.save(s);
    }
    @PostMapping("/courses") public Course add(@Valid @RequestBody Course c) { c.id = null; return courses.save(c); }
    @PostMapping("/enrollments") public void add(@Valid @RequestBody Enrollment e) { e.id = null; enrollments.save(e); }

    // enrollments are removed first, because they point to the student
    @DeleteMapping("/students/{id}") @Transactional
    public void delete(@PathVariable Long id) {
        enrollments.deleteByStudentId(id);
        students.deleteById(id);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> duplicate() {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("This record already exists (roll number, email, course code or enrollment).");
    }
}
