package com.campusflow;

import java.util.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CampusFlowApplication {
    public static void main(String[] args) { SpringApplication.run(CampusFlowApplication.class, args); }

    // adds sample data on the first run only
    @Bean
    CommandLineRunner seed(DepartmentRepository departments, StudentRepository students,
                           CourseRepository courses, EnrollmentRepository enrollments) {
        return args -> {
            if (departments.count() > 0) return;
            List<Department> d = departments.saveAll(List.of(new Department("Data Science"),
                    new Department("Computer Science"), new Department("IT"), new Department("Mathematics")));
            String[] titles = {"Data Science", "Java Programming", "DBMS", "Web Development", "Statistics", "Python"};
            String[] names = {"Anamika Chauhan", "Priyanshu Negi", "Ritika Sharma", "Aman Rawat", "Sneha Pant", "Rohan Singh", "Neha Joshi"};
            int[] dept = {0, 1, 0, 0, 2, 1, 2};
            List<Course> c = new ArrayList<>();
            for (int i = 0; i < titles.length; i++) {
                Course course = new Course();
                course.code = "C10" + (i + 1);
                course.title = titles[i];
                c.add(courses.save(course));
            }
            for (int i = 0; i < names.length; i++) {
                Student s = new Student();
                s.rollNo = "S00" + (i + 1);
                s.name = names[i];
                s.email = names[i].toLowerCase().replace(' ', '.') + "@example.com";
                s.department = d.get(dept[i]);
                Enrollment e = new Enrollment();
                e.student = students.save(s);
                e.course = c.get(i % c.size());
                enrollments.save(e);
            }
        };
    }
}
