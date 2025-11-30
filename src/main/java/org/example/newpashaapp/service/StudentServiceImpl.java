package org.example.newpashaapp.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.example.newpashaapp.api.generated.model.StudentDTO;
import org.example.newpashaapp.entity.Group;
import org.example.newpashaapp.entity.Student;
import org.example.newpashaapp.error.LocalApiExceptions.StudentAlreadyExistsException;
import org.example.newpashaapp.error.LocalApiExceptions.StudentNotFoundException;
import org.example.newpashaapp.repository.GroupRepository;
import org.example.newpashaapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private GroupRepository groupRepository;

    @Transactional
    public void addNewStudentToGroup(StudentDTO studentDTO) {
        try {
        studentRepository.findStudent(studentDTO.getName(),studentDTO.getSurname(),studentDTO.getEnrollmentDate());
        log.debug("StudentAlreadyExistsException with this info: {},{},{}",studentDTO.getName(),studentDTO.getSurname(),studentDTO.getEnrollmentDate());
        throw new StudentAlreadyExistsException(studentDTO.getName() + "," + studentDTO.getSurname());
        }
        catch (StudentNotFoundException exception) {
            Group groupByNumber = groupRepository.findGroupByNumber(studentDTO.getGroupNumber());
            Student student = new Student(studentDTO.getName(), studentDTO.getSurname(), studentDTO.getEnrollmentDate(), groupByNumber);
            studentRepository.save(student);
        }
    }

    @Transactional
    public void removeStudentFromGroup(StudentDTO studentDTO) {
        Student student = studentRepository.
                findStudent(studentDTO.getName(),
                        studentDTO.getSurname(),
                        studentDTO.getEnrollmentDate());
        studentRepository.delete(student);
    }
}
