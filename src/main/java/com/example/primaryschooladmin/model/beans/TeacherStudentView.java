// com/example/primaryschooladmin/model/beans/TeacherStudentView.java
package com.example.primaryschooladmin.model.beans;

import java.sql.Date;

public class TeacherStudentView {

    private int studentId;
    private int classId;
    private String studentName;
    private String className;
    private String guardianName;
    private String guardianContact;
    private Double averageGrade;

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getGuardianName() { return guardianName; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }

    public String getGuardianContact() { return guardianContact; }
    public void setGuardianContact(String guardianContact) { this.guardianContact = guardianContact; }

    public Double getAverageGrade() { return averageGrade; }
    public void setAverageGrade(Double averageGrade) { this.averageGrade = averageGrade; }

    public void setStudentSurname(String surname) {
    }

    public void setGender(String gender) {
    }

    public void setDob(Date dob) {
    }

    public void setClassId(int classId) {
    }

    public int getClassId() {
        return classId;
    }
}
