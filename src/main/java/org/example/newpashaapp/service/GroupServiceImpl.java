package org.example.newpashaapp.service;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.example.newpashaapp.api.generated.model.GroupDTORequest;
import org.example.newpashaapp.api.generated.model.GroupDTOResponse;
import org.example.newpashaapp.entity.Group;
import org.example.newpashaapp.entity.Student;
import org.example.newpashaapp.error.LocalApiExceptions.GroupAlreadyExistsException;
import org.example.newpashaapp.error.LocalApiExceptions.GroupNotFoundException;
import org.example.newpashaapp.mapper.GroupMapper;
import org.example.newpashaapp.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
public class GroupServiceImpl implements GroupService {

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private GroupMapper groupMapper;

    @Transactional
    public GroupDTOResponse addNewGroup(GroupDTORequest groupDTORequest) {
        try {
            groupRepository.findGroupByNumber(groupDTORequest.getNumber());
            log.debug("GroupAlreadyExistsException with group number: {}", groupDTORequest.getNumber());
            throw new GroupAlreadyExistsException(groupDTORequest.getNumber());
        } catch (GroupNotFoundException exception) {
            Group group = new Group(groupDTORequest.getNumber(), groupDTORequest.getDepartment());
            List<Student> studentsList = groupDTORequest.getStudents().stream()
                    .map(studentDTO -> new Student(studentDTO.getName(), studentDTO.getSurname(), studentDTO.getEnrollmentDate(), group))
                    .toList();
            group.setStudents(studentsList);
            groupRepository.save(group);
            return getGroupByNumber(group.getNumber());
        }
    }

    public GroupDTOResponse getGroupByNumber(String groupNumber) {
        Group groupByNumber = groupRepository.findGroupByNumber(groupNumber);
        return groupMapper.mapGroupToDTO(groupByNumber);
    }

    public List<GroupDTOResponse> getAllGroups() {
        List<Group> allGroups = groupRepository.findAll();
        return allGroups.stream().map(group -> groupMapper.mapGroupToDTO(group)).toList();
    }
}
