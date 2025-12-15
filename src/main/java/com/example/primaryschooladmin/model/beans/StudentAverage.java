package com.example.primaryschooladmin.model.beans;

public class StudentAverage {
    private int studentId;
    private String studentName; // full name
    private double averageMark;

    public StudentAverage() {}

    public StudentAverage(int studentId, String studentName, double averageMark) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.averageMark = averageMark;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public double getAverageMark() { return averageMark; }
    public void setAverageMark(double averageMark) { this.averageMark = averageMark; }
}
