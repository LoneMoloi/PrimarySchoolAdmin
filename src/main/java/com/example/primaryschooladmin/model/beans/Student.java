package com.example.primaryschooladmin.model.beans;

import java.math.BigDecimal;
import java.sql.Date;

public class Student {
    private int studentId;
    private String name;
    private String surname;
    private String birthCertNo;
    private String gender;
    private Date dob;
    private String address;
    private String guardianName;
    private String guardianContact;
    private String guardianEmail;
    private Date registrationDate;
    private String status;
    private int classId;
    private double averageGrade;

    public Student() {}

    public Student(int studentId, String name, String surname, String birthCertNo, String gender,
                   Date dob, String address, String guardianName, String guardianContact,
                   String guardianEmail, Date registrationDate, String status, int classId, double averageGrade) {
        this.studentId = studentId;
        this.name = name;
        this.surname = surname;
        this.birthCertNo = birthCertNo;
        this.gender = gender;
        this.dob = dob;
        this.address = address;
        this.guardianName = guardianName;
        this.guardianContact = guardianContact;
        this.guardianEmail = guardianEmail;
        this.registrationDate = registrationDate;
        this.status = status;
        this.classId = classId;
        this.averageGrade = averageGrade;
    }

    public Student(int studentId, String name, String surname, String gender, Date dob, String address, String guardianName, String guardianContact, String guardianEmail, int classId, BigDecimal averageGrade) {
    }

    public Student(int studentId, String name, String surname, String gender, Date dob, String parentContact, String address, String className) {
    }

    // Getters and setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getBirthCertNo() { return birthCertNo; }
    public void setBirthCertNo(String birthCertNo) { this.birthCertNo = birthCertNo; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getGuardianName() { return guardianName; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }

    public String getGuardianContact() { return guardianContact; }
    public void setGuardianContact(String guardianContact) { this.guardianContact = guardianContact; }

    public String getGuardianEmail() { return guardianEmail; }
    public void setGuardianEmail(String guardianEmail) { this.guardianEmail = guardianEmail; }

    public Date getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(Date registrationDate) { this.registrationDate = registrationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getClassId() { return classId; }
    public void setClassId(int classId) { this.classId = classId; }

    public double getAverageGrade() { return averageGrade; }
    public void setAverageGrade(double averageGrade) { this.averageGrade = averageGrade; }

    public String getFullName() { return name + " " + surname; }
}
