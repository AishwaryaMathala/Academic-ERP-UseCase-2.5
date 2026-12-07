package com.academic.erp.entity;
import jakarta.persistence.*;
@Entity @Table(name="courses") public class Course {
 @Id @Column(name="course_id") private Long id;
 @Column(name="course_code", nullable=false, unique=true) private String courseCode;
 @Column(nullable=false) private String name; private String description; private Integer year; private String term; private Integer credits; private Integer capacity;
 public Long getId(){return id;} public String getCourseCode(){return courseCode;} public String getName(){return name;} public String getDescription(){return description;} public Integer getYear(){return year;} public String getTerm(){return term;} public Integer getCredits(){return credits;} public Integer getCapacity(){return capacity;}
}
