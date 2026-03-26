package com.example.welcom.validator;

import com.example.welcom.entity.Student;

public class StudentValidator {

    public boolean isValid(Student student) {
        if (student == null) return false;
        if (student.getReference() == null || student.getReference().isBlank()) return false;
        if (student.getFirstName() == null || student.getFirstName().isBlank()) return false;
        if (student.getLastName() == null || student.getLastName().isBlank()) return false;
        return true;
    }
}