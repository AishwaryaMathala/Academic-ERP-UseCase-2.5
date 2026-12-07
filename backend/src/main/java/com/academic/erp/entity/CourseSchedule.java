package com.academic.erp.entity;
import jakarta.persistence.*;
@Entity @Table(name="course_schedule") public class CourseSchedule {
 @Id private Long id;
 @Column(name="course_id") private Long courseId;
 private String day; private String time; private String room; private String building;
 public Long getId(){return id;} public Long getCourseId(){return courseId;} public String getDay(){return day;} public String getTime(){return time;} public String getRoom(){return room;} public String getBuilding(){return building;}
}
