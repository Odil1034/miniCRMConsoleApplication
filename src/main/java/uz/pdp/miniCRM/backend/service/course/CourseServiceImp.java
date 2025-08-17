package uz.pdp.miniCRM.backend.service.course;

import uz.pdp.miniCRM.backend.models.course.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

public class CourseServiceImp implements CourseService {

    List<Course> courses;
    private int size;

    public CourseServiceImp() {
        this.courses = new ArrayList<>();
        this.size = 0;
    }

    @Override
    public boolean create(String title, String teacherName, int capacity) {
        Properties properties = new Properties();
        properties.setProperty("username", "postgres");
        properties.setProperty("password", "1034");
        try {
            Connection connection = DriverManager.getConnection("jdbc:postgres://localhost:1034/minicrm?currentSchema=public", properties);
            Statement statement = connection.createStatement();
//            statement.execute("INSERT INTO users()");

            connection.close();
        } catch (SQLException e) {
            System.out.println(e);
        }
        return false;
    }

    @Override
    public boolean create(Course course) {
        return false;
    }

    @Override
    public Course findById(UUID id) {
        return null;
    }

    @Override
    public Course update(Course course) {
        return null;
    }

    @Override
    public void delete(Course course) {

    }

    @Override
    public List<Course> getAll() {
        return List.of();
    }
}
