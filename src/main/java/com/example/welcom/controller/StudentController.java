package com.example.welcom.controller;


import com.example.welcom.entity.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {
    private List<Student> students= new ArrayList<>();

    @GetMapping("/welcom")
    public String welcom(@RequestParam String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public List<String> addStudent(@RequestBody List<Student> newStudents) {
        students.addAll(newStudents);
        return students.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.toList());
    }

    @GetMapping("/students")
    public ResponseEntity<String> getStudents(
            @RequestHeader(value = "Accept", defaultValue = "text/plain") String acceptHeader) {

        if (acceptHeader.contains("text/plain")) {
            // Format texte : un nom par ligne
            String result = students.stream()
                    .map(s -> s.getFirstName() + " " + s.getLastName())
                    .collect(Collectors.joining("\n"));
            return ResponseEntity.ok()
                    .header("Content-Type", "text/plain")
                    .body(result);
        } else {
            return ResponseEntity.status(415)
                    .body("Format non supporté");
        }
    }

}
