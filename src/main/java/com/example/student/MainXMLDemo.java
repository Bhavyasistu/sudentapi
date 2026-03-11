package com.example.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXMLDemo {
    public static void main(String[] args) {
        // Load Spring container
    	ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        // Retrieve student1
        Student student1 = (Student) context.getBean("student1");
        System.out.println("Student1 - Constructor Injection:");
        System.out.println(student1.getStudentId() + " " + student1.getName() + " " +
                           student1.getCourse() + " " + student1.getYear());

        // Retrieve student2
        Student student2 = (Student) context.getBean("student2");
        System.out.println("Student2 - Setter Injection:");
        System.out.println(student2.getStudentId() + " " + student2.getName() + " " +
                           student2.getCourse() + " " + student2.getYear());
    }
}