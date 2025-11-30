package org.example.newpashaapp.repository;

import org.example.newpashaapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("SELECT s FROM Student s WHERE s.name = :name AND s.surname = :surname AND s.date = :enrollmentDate")
    Student findStudent(String name,String surname,LocalDate enrollmentDate);

}
