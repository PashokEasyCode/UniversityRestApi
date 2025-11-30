package org.example.newpashaapp.controller;


import org.example.newpashaapp.api.generated.controller.GroupsApi;
import org.example.newpashaapp.api.generated.model.GroupDTORequest;
import org.example.newpashaapp.api.generated.model.GroupDTOResponse;
import org.example.newpashaapp.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping
public class UniversityGroupController implements GroupsApi {


    @Autowired
    public GroupService groupService;

    @Override
    public ResponseEntity<GroupDTOResponse> addNewGroup(GroupDTORequest groupDTORequest) {
        GroupDTOResponse group = groupService.addNewGroup(groupDTORequest);
        return ResponseEntity.status(201).body(group);
    }

    @Override
    public ResponseEntity<List<GroupDTOResponse>> getAllGroups() {
        List<GroupDTOResponse> groups = groupService.getAllGroups();
        return ResponseEntity.ok(groups);
    }

    @Override
    public ResponseEntity<GroupDTOResponse> getGroupByNumber(String groupNumber) {
        GroupDTOResponse group = groupService.getGroupByNumber(groupNumber);
            return ResponseEntity.status(HttpStatus.FOUND).body(group);
    }
}
