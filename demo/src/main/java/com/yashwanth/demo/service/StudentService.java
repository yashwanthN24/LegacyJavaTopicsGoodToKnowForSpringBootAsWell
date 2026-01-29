package com.yashwanth.demo.service;

import com.yashwanth.demo.RepositoryLayer.StudentRepository;
import com.yashwanth.demo.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Scope("prototype")
public class StudentService {

    public StudentRepository getRepo() {
        return repo;
    }


    @Autowired
    public void setRepo(StudentRepository repo) {
        this.repo = repo;
    }

    private StudentRepository repo;




    public void addStudent(Student s){
        System.out.println("adding student" );
        repo.save(s);
    }

    public List<Student> getAllStudents() {

        return repo.findAll();
    }
}
