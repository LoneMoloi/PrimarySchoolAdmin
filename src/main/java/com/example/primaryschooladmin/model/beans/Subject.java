package com.example.primaryschooladmin.model.beans;

/**
 * Represents a subject taught at the school.
 * Each subject can be linked to a specific teacher.
 */
public class Subject {
    private int subjectId;
    private String subjectName;
    private int teacherId;
    private String teacherName; // for display only

    public Subject() {}

    public Subject(int subjectId, String subjectName, int teacherId, String teacherName) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.teacherId = teacherId;
        this.teacherName = teacherName;
    }

    public Subject(String subjectName, int teacherId) {
        this.subjectName = subjectName;
        this.teacherId = teacherId;
    }

    public Subject(int subjectId, String subjectName, int teacherId) {
    }

    public int getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(int subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }
}
