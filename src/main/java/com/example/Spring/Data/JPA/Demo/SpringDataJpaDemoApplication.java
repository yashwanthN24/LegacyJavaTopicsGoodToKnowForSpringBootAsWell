package com.example.Spring.Data.JPA.Demo;

import com.example.Spring.Data.JPA.Demo.RepositoryLayer.StudentRepo;
import com.example.Spring.Data.JPA.Demo.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaDemoApplication {

	public static void main(String[] args) {

		ApplicationContext context =  SpringApplication.run(SpringDataJpaDemoApplication.class, args);

		StudentRepo repo = context.getBean(StudentRepo.class);

		Student s1 = context.getBean(Student.class);
		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);
		Student s4 = context.getBean(Student.class);

		s1.setRollno(101);
		s1.setName("Navin");
		s1.setMarks(75);

		s2.setRollno(102);
		s2.setName("Kiran");
		s2.setMarks(88);

		s3.setRollno(103);
		s3.setName("Harsh");
		s3.setMarks(78);

		s4.setRollno(104);
		s4.setName("Harshit");
		s4.setMarks(100);


//		repo.save(s2);
//		repo.save(s3);


//		repo.save(s4);

//		To get all rows/entries in databases
		System.out.println(repo.findAll());


//		To get a row by its Primary Key Id value

		Optional<Student> s = repo.findById(101);
		System.out.println(s.orElse(new Student()));


		System.out.println(repo.findByName("Navin"));

		System.out.println(repo.findByMarks(78));


		System.out.println(repo.findByMarksGreaterThan(80));

		repo.save(s4);

		System.out.println(repo.findByMarks(100));


		repo.delete(s2);


		System.out.println(repo.findAll());

	}

}
