package com.institute;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppXMLConfig {

    public static void main(String[] args) {
        // Load Spring container from XML file
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-config.xml");

        // Get beans
        Student student1 = (Student) context.getBean("studentConstructor");
        Student student2 = (Student) context.getBean("studentSetter");

        // Print values
        System.out.println("Constructor Injection: " + student1);
        System.out.println("Setter Injection: " + student2);
    }
}