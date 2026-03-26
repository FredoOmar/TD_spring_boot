package com.example.welcom.controller;

import com.example.welcom.entity.Student;
import com.example.welcom.exception.BadRequestException;
import com.example.welcom.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/welcom")
    public ResponseEntity<String> welcom(@RequestParam String name) {
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Paramètre NOM requis.");
        }
        return ResponseEntity.ok("Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudent(@RequestBody List<Student> newStudents) {
        try {
            List<Student> result = service.addStudents(newStudents);
            return ResponseEntity.status(201).body(result);
        } catch (BadRequestException e) {
            return ResponseEntity.status(400).build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents(
            @RequestHeader(value = "Accept", required = false) String acceptHeader) {
        try {
            if (acceptHeader == null || acceptHeader.isBlank()) {
                return ResponseEntity.status(400).build();
            }
            if (acceptHeader.contains("text/plain") || acceptHeader.contains("application/json")) {
                return ResponseEntity.ok().body(service.getAllStudents());
            }
            return ResponseEntity.status(501).build();
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}
