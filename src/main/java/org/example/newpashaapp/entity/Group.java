package org.example.newpashaapp.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@Entity
@Table(name = "groups")
public class Group {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @Column(name = "number")
  private String number;

  @Column(name = "department")
  private String department;

  @OneToMany(cascade = {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH}, mappedBy = "group")
  private List<Student> students;


    public Group(String number, String department, List<Student> students) {
        this.number = number;
        this.department = department;
        this.students = students;
    }

    public Group(String number, String department) {
        this.number = number;
        this.department = department;
    }
}
