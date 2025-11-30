package org.example.newpashaapp.service;

import org.example.newpashaapp.api.generated.model.StudentDTO;

public interface StudentService {

    void addNewStudentToGroup(StudentDTO studentDTO);

    void removeStudentFromGroup(StudentDTO studentDTO);




}
