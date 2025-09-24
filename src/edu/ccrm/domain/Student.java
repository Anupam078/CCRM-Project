package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.List;

public class Student extends Person{
    private long id;
    private String regNo;
    private String status;
    private List<Course> enrolledCourses;
    private LocalDate enrollmentDate;
    public long getId() {
        return id;
    }
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }
    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getRegNo() {
        return regNo;
    }
    @Override
    public String toString() {
        return "Student [regNo=" + regNo + ", Name="+getFullName()+", status=" + status +"]";
    }
    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    @Override
    public String getProfileDetails(){
        return "Student Name: "+ this.getFullName();
    }
    
}
