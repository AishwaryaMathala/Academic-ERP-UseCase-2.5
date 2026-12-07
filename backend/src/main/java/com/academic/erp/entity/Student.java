package com.academic.erp.entity;
import jakarta.persistence.*;
@Entity @Table(name="students") public class Student {
 @Id @Column(name="student_id") private Long id;
 @Column(name="roll_number", nullable=false, unique=true) private String rollNumber;
 @Column(name="first_name") private String firstName; @Column(name="last_name") private String lastName; private String email;
 public Long getId(){return id;} public String getRollNumber(){return rollNumber;} public String getFirstName(){return firstName;} public String getLastName(){return lastName;} public String getEmail(){return email;}
}
