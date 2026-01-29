package com.yashwanth.demo.RepositoryLayer;


import com.yashwanth.demo.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    public JdbcTemplate getJdbc() {
        return jdbc;
    }

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private JdbcTemplate jdbc;


    public void save(Student s) {


        String sql = "insert into student values (? , ?  , ?)";


        int rows = jdbc.update(sql , s.getRollno() , s.getName() , s.getMarks());
        System.out.println("Added");
        System.out.println(rows + " effected ");
    }

    public List<Student> findAll() {
        List<Student> s = new ArrayList<>();
        String sql = "select * from student";



        return jdbc.query(sql ,(ResultSet rs, int rowNum) -> {
            Student s1 = new Student();
            s1.setRollno(rs.getInt("rollno"));
            s1.setName(rs.getString("name"));
            s1.setMarks(rs.getInt("marks"));

            return s1;
        } );

    }
}
