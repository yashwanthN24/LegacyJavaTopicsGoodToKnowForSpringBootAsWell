package com.yashwanth.demo;

import com.yashwanth.demo.model.Student;
import com.yashwanth.demo.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		 ApplicationContext context =  SpringApplication.run(DemoApplication.class, args);

		 Student s1 = context.getBean(Student.class);
		 s1.setName("Yash");
		 s1.setRollno(104);
		 s1.setMarks(88);
		System.out.println(s1);
		StudentService se = context.getBean(StudentService.class);

		 se.addStudent(s1);

		 List<Student> students = se.getAllStudents();
		System.out.println(students);

	}

}
