package com.example;

import com.example.config.HibernateConfig;
import com.example.entity.Student;
import com.example.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AppMain {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateConfig.class);

        StudentService studentService = context.getBean(StudentService.class);

        studentService.addStudent(new Student("Aariz", 20));
        studentService.addStudent(new Student("Rahul", 22));

        studentService.fetchStudents()
                .forEach(s -> System.out.println(s.getId() + " | " + s.getName() + " | " + s.getAge()));

        context.close();
    }
}
