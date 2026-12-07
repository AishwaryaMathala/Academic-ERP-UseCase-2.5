package com.academic.erp.entity;
import jakarta.persistence.*;
@Entity @Table(name="domains") public class Domain {
 @Id @Column(name="domain_id") private Long id;
 @Column(nullable=false, unique=true) private String program;
 private String batch; private Integer capacity; private String qualification;
 public Long getId(){return id;} public String getProgram(){return program;} public String getBatch(){return batch;} public Integer getCapacity(){return capacity;} public String getQualification(){return qualification;}
}
