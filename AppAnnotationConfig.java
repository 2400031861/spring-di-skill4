package com.institute;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.institute") // Scan this package for @Component
public class AppAnnotationConfig {

    public static void main(String[] args) {

        // Load Spring container
        ApplicationContext context = new AnnotationConfigApplicationContext(AppAnnotationConfig.class);

        // Retrieve the Student bean
        Student student = (Student) context.getBean("studentAnnotation");

        // Inject values using setters
        student.setStudentId(101);
        student.setName("Alice");
        student.setCourse("CS & IT");
        student.setYear("2026");

        // Print injected values
        System.out.println("Annotation-based Injection: " + student);
    }
}