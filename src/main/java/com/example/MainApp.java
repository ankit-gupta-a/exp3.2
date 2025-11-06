package com.example;

import com.example.config.AppConfig;
import com.example.entity.Student;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Student student = context.getBean(Student.class);
        System.out.println("Student object created via Spring DI: " + student);
        context.close();
    }
}