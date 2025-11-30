package org.example.newpashaapp.repository;

import jakarta.transaction.Transactional;
import org.example.newpashaapp.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface GroupRepository extends JpaRepository<Group,Integer> {


    Group findGroupByNumber(String number);
}
