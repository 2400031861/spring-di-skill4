package com.institute;

import org.springframework.stereotype.Component;

// Make this class a Spring Bean
@Component("studentAnnotation")
public class Student {

    private int studentId;
    private String name;
    private String course;
    private String year;

    public Student() {} // Default constructor

    // Setter methods
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setYear(String year) { this.year = year; }

    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", name=" + name + ", course=" + course + ", year=" + year + "]";
    }
}