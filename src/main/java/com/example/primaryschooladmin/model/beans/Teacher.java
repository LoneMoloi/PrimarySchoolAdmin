package com.example.primaryschooladmin.model.beans;

import java.sql.Date;

public class Teacher {
    private int teacherId;
    private int userId;
    private String name;
    private String surname;
    private String gender;
    private Date dob;
    private String contactNo;
    private String address;
    private String qualifications;
    private Date joinDate;

    public Teacher() {}

    public Teacher(int teacherId, int userId, String name, String surname, String gender, Date dob,
                   String contactNo, String address, String qualifications, Date joinDate) {
        this.teacherId = teacherId;
        this.userId = userId;
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.dob = dob;
        this.contactNo = contactNo;
        this.address = address;
        this.qualifications = qualifications;
        this.joinDate = joinDate;
    }

    public Teacher(String name, String surname, String gender, Date dob,
                   String contactNo, String address, String qualifications, Date joinDate) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
        this.dob = dob;
        this.contactNo = contactNo;
        this.address = address;
        this.qualifications = qualifications;
        this.joinDate = joinDate;
    }

    // Getters and setters
    public int getTeacherId() { return teacherId; }
    public void setTeacherId(int teacherId) { this.teacherId = teacherId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getQualifications() { return qualifications; }
    public void setQualifications(String qualifications) { this.qualifications = qualifications; }

    public Date getJoinDate() { return joinDate; }
    public void setJoinDate(Date joinDate) { this.joinDate = joinDate; }

    public String getFullName() {
        return name + " " + surname;
    }
}
