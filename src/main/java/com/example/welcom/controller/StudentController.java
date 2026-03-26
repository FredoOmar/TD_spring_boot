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
    private List<Student> students= new ArrayList<>();

    @GetMapping("/welcom")
    public ResponseEntity<String> welcom(@RequestParam String name) {
        if (name == null ||name.isBlank()) {
            return ResponseEntity
                    .badRequest()
                    .body("Paramettre NOM requis. entree votre nom dans /welcom?name= Fredo. par exemple ");
        }
        return ResponseEntity.ok ( "Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudent(@RequestBody List<Student> newStudents) {
        try{
            students.addAll(newStudents);
            return ResponseEntity
                    .status(201)
                    .body(students);
        }catch (Exception e){
            return ResponseEntity
                    .status(500)
                    .build();
        }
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
