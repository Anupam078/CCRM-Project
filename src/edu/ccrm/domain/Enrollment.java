package edu.ccrm.domain;

import java.time.LocalDate;

public class Enrollment {

    private Student student;
    private Course course;
    private LocalDate enrollmentDate;
    private Grade grade; 

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = LocalDate.now(); 
        this.grade = Grade.NOT_GRADED; 
    }


    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Grade getGrade() {
    return grade;
}

public void setGrade(Grade grade) {
    this.grade = grade;
}

    @Override
    public String toString() {
        return "Enrollment[" +
                "Student=" + student.getFullName() +
                ", Course=" + course.getTitle() +
                ", Grade=" + grade +
                ']';
    }
}