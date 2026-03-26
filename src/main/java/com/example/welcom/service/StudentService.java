package com.example.welcom.service;

import com.example.welcom.entity.Student;
import com.example.welcom.exception.BadRequestException;
import com.example.welcom.repository.StudentRepository;
import com.example.welcom.validator.StudentValidator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;
    private final StudentValidator validator;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
        this.validator = new StudentValidator();  // ← instanciation ici
    }

    public List<Student> addStudents(List<Student> newStudents) {
        for (Student s : newStudents) {
            if (!validator.isValid(s)) {          // ← appel ici
                throw new BadRequestException(
                        "Etudiant invalide : référence, prénom et nom sont obligatoires"
                );
            }
        }
        repository.saveAll(newStudents);
        return repository.findAll();
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}