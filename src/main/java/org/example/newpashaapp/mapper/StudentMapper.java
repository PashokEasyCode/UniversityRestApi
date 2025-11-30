package org.example.newpashaapp.mapper;

import org.example.newpashaapp.api.generated.model.StudentDTO;
import org.example.newpashaapp.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper
public interface StudentMapper {

    @Mapping(source = "date",target = "enrollmentDate")
    @Mapping(source = "group.number", target = "groupNumber")
    StudentDTO mapStudentToDTO(Student student);

    List<StudentDTO> mapStudListToDTO(List<Student> students);

}
