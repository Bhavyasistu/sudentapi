package com.example.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotationDemo {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Student student = context.getBean(Student.class);

        System.out.println("Student - Annotation Configuration:");
        System.out.println(student.getStudentId() + " "
                + student.getName() + " "
                + student.getCourse() + " "
                + student.getYear());
    }
}