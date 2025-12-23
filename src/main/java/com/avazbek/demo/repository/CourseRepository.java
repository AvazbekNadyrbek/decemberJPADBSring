package com.avazbek.demo.repository;

import com.avazbek.demo.Course;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository // this is talk to database
public class CourseRepository {

    @Autowired
    private final JdbcTemplate jdbcTemplate;

    public CourseRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    private static String INSERT_QUERY =
            """
            insert into course(id, name, author)
            values(?,?,?);
            
            """;

    private static String INSERT_DELETING_QUERY =
            """
            delete from course where id = ?
            """;

    public void insert() {
        jdbcTemplate.update(INSERT_QUERY);
    }

    public void insertCourse(Course course) {
        jdbcTemplate.update(INSERT_QUERY, course.getId(), course.getName(), course.getAuthor());
    }

    public void deleteCourse(Long id) {
        jdbcTemplate.update(INSERT_DELETING_QUERY, id);
    }
}
