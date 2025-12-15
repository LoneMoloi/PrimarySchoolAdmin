package com.example.primaryschooladmin.model.beans;

public class SubjectPerformance {
    private int subjectId;
    private String subjectName;
    private double averageMark;

    public SubjectPerformance() {}

    public SubjectPerformance(int subjectId, String subjectName, double averageMark) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.averageMark = averageMark;
    }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public double getAverageMark() { return averageMark; }
    public void setAverageMark(double averageMark) { this.averageMark = averageMark; }
}
