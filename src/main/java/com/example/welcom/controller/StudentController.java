package com.example.welcom.controller;


import com.example.welcom.entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {
    private List<Student> students = new ArrayList<>();

    @GetMapping("/welcom")
    public ResponseEntity<String> welcom(@RequestParam String name) {
        if (name == null || name.isBlank()) {
            return ResponseEntity
                    .badRequest()
                    .body("Paramettre NOM requis. entree votre nom dans /welcom?name= Fredo. par exemple ");
        }
        return ResponseEntity.ok("Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudent(@RequestBody List<Student> newStudents) {
        try {
            students.addAll(newStudents);
            return ResponseEntity
                    .status(201)
                    .body(students);
        } catch (Exception e) {
            return ResponseEntity
                    .status(500)
                    .build();
        }
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents(
            @RequestHeader(value = "Accept", required = false) String acceptHeader) {
        try {
            if (acceptHeader == null || acceptHeader.isBlank()) {
                return ResponseEntity
                        .status(400)
                        .build();
            }
            if (acceptHeader.contains("text/plain") || acceptHeader.contains("application/json")) {
                return ResponseEntity
                        .status(200)
                        .body(students);
            }
            return ResponseEntity
                    .status(501)
                    .build();
        } catch (Exception e) {
            return ResponseEntity
                    .status(500)
                    .build();
        }
    }
}