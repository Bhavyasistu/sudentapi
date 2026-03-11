package com.example.student;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {
        Student s = new Student();
        s.setStudentId(201);
        s.setName("Charlie");
        s.setCourse("Spring");
        s.setYear(1);
        return s;
    }
}