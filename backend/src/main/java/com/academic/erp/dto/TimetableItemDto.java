package com.academic.erp.dto;
public record TimetableItemDto(Long courseId, String courseCode, String courseName, String day, String time, String room, String building, String facultyName, Integer credits) {}
