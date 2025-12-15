package com.example.primaryschooladmin.model.beans;

public class ClassPerformance {
    private int classId;
    private String className;
    private double averageMark;

    public ClassPerformance() {}

    public ClassPerformance(int classId, String className, double averageMark) {
        this.classId = classId;
        this.className = className;
        this.averageMark = averageMark;
    }

    public int getClassId() { return classId; }
    public void setClassId(int classId) { this.classId = classId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public double getAverageMark() { return averageMark; }
    public void setAverageMark(double averageMark) { this.averageMark = averageMark; }
}
