package com.example.studentapi.controller;

import com.example.studentapi.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final Map<Integer, Student> students = new ConcurrentHashMap<>();

    // POST /api/students  -> Add a student
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        if (students.containsKey(student.id())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();   // 409: ID already exists
        }
        students.put(student.id(), student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);  // 201
    }

    // GET /api/students  -> All students
    @GetMapping
    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    // GET /api/students/{id}  -> One student
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        Student student = students.get(id);
        if (student == null) {
            return ResponseEntity.notFound().build();                    // 404
        }
        return ResponseEntity.ok(student);                               // 200
    }

    // PUT /api/students/{id}  -> Update a student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id, @RequestBody Student updated) {
        if (!students.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        Student student = new Student(id, updated.name(), updated.email(),
                                      updated.department(), updated.semester());
        students.put(id, student);
        return ResponseEntity.ok(student);
    }

    // DELETE /api/students/{id}  -> Delete a student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable int id) {
        if (students.remove(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();                       // 204
    }
}
