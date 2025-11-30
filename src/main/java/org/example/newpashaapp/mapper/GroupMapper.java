package org.example.newpashaapp.mapper;


import org.example.newpashaapp.api.generated.model.GroupDTOResponse;
import org.example.newpashaapp.entity.Group;
import org.example.newpashaapp.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.List;

@Mapper(uses = StudentMapper.class)
public interface GroupMapper {

    @Mapping(target = "studentAmount", source = "students", qualifiedByName = "countStudentsByGroup")
    @Mapping(target = "students", source = "students")
    GroupDTOResponse mapGroupToDTO(Group group);

    @Named("countStudentsByGroup")
    default Integer studentListAmount(List<Student> students) {
        return students != null ? students.size() : 0;
    }
}
