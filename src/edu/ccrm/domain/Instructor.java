package edu.ccrm.domain;

public class Instructor extends Person {

    private String department;
    private String officeNumber;

    @Override
    public String getProfileDetails() {
        return "Instructor: " + getFullName() + " | Department: " + department;
    }


    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getOfficeNumber() {
        return officeNumber;
    }

    public void setOfficeNumber(String officeNumber) {
        this.officeNumber = officeNumber;
    }
}
