package org.example.newpashaapp.service;

import org.example.newpashaapp.api.generated.model.GroupDTORequest;
import org.example.newpashaapp.api.generated.model.GroupDTOResponse;

import java.util.List;

public interface GroupService {

    GroupDTOResponse addNewGroup(GroupDTORequest groupDTORequest);

    GroupDTOResponse getGroupByNumber(String groupNumber);

    List<GroupDTOResponse> getAllGroups();


}
