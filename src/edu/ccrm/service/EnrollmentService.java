package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollments = new ArrayList<>();


    public boolean enrollStudent(Student student, Course course) {
        for (Enrollment existingEnrollment : this.enrollments) {
            if (existingEnrollment.getStudent().equals(student) &&
                existingEnrollment.getCourse().equals(course)) {
                System.out.println("Error: Student " + student.getFullName() + 
                                   " is already enrolled in " + course.getTitle());
                return false; 
            }
        }

        Enrollment newEnrollment = new Enrollment(student, course);
        this.enrollments.add(newEnrollment);
        System.out.println("Success: " + student.getFullName() + 
                           " enrolled in " + course.getTitle());
        return true;
    }


    public List<Enrollment> getAllEnrollments() {
        return this.enrollments;
    }
}
