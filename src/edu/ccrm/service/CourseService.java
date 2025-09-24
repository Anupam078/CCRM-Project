package edu.ccrm.service;

import edu.ccrm.domain.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        this.courses.add(course);
        System.out.println("Course added: " + course.getTitle());
    }

    public List<Course> getAllCourses() {
        return this.courses;
    }
    public Course findCourseByCode(String code) {
        for (Course course : this.courses) {
            if (course.getCode().equalsIgnoreCase(code)) {
                return course;
            }
        }
        return null;
    }
}