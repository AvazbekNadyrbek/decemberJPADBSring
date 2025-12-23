package com.avazbek.demo;

import com.avazbek.demo.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseJbdcCommandLineRunner implements CommandLineRunner {

    @Autowired
    private final CourseRepository courseRepository;

    public CourseJbdcCommandLineRunner(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        courseRepository.insertCourse(
                new Course(1L,"Avazbek", "Hello")
                );
        courseRepository.insertCourse(
                new Course(2L,"DAUT", "Hello DAUT")
        );
        courseRepository.insertCourse(
                new Course(3L,"Avazbek NADYRBEK", "Hello NADYRBEK")
        );
        courseRepository.deleteCourse(1L);
    }
}
