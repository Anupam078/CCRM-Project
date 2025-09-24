package edu.ccrm.domain;

public class Course {

    private String code;
    private String title;
    private int credit;
    private Instructor instructor; 
    private Semester semester;
    private String department;

    
    private Course(Builder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credit = builder.credit;
        this.instructor = builder.instructor;
        this.semester = builder.semester;
        this.department = builder.department;
    }

  
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredit() { return credit; }
    public Instructor getInstructor() { return instructor; }
    public Semester getSemester() { return semester; }
    public String getDepartment() { return department; }
    
    @Override
    public String toString() {
        return "Course[Code=" + code + ", Title=" + title + ", Credits=" + credit + "]";
    }


    public static class Builder {
        private String code;
        private String title;
        private int credit;
        private Instructor instructor;
        private Semester semester;
        private String department;

        public Builder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public Builder credit(int credit) {
            this.credit = credit;
            return this; 
        }

        public Builder instructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public Builder semester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Course build() {
            
            return new Course(this);
        }
    }
}