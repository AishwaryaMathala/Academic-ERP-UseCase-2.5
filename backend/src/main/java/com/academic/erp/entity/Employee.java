package com.academic.erp.entity;
import jakarta.persistence.*;
@Entity @Table(name="employees") public class Employee {
 @Id @Column(name="employee_id") private Long id;
 @Column(name="first_name") private String firstName; @Column(name="last_name") private String lastName; private String email; private String title;
 public Long getId(){return id;} public String getFirstName(){return firstName;} public String getLastName(){return lastName;} public String getEmail(){return email;} public String getTitle(){return title;}
}
