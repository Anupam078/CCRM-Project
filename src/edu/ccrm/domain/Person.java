package edu.ccrm.domain;

public abstract class Person {
    private String fullName;
    private String email;
    public abstract String getProfileDetails();
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
