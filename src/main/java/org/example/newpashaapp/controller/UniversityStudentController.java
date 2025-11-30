package org.example.newpashaapp.controller;

import org.example.newpashaapp.api.generated.controller.StudentsApi;
import org.example.newpashaapp.api.generated.model.StudentDTO;
import org.example.newpashaapp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UniversityStudentController implements StudentsApi {


    @Autowired
    private StudentService studentService;

    @Override
    public ResponseEntity<Void> addNewStudentToGroup(StudentDTO studentDTO) {
        studentService.addNewStudentToGroup(studentDTO);
        return ResponseEntity.status(201).build();
    }

    @Override
    public ResponseEntity<Void> removeStudentFromGroup(StudentDTO studentDTO) {
        studentService.removeStudentFromGroup(studentDTO);
        return ResponseEntity.status(200).build();
    }
}
