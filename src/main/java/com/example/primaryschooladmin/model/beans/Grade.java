package com.example.primaryschooladmin.model.beans;

import java.sql.Timestamp;

public class Grade {
    private int gradeId;
    private int studentId;
    private int subjectId;
    private int teacherId;
    private int classId;
    private double mark;
    private String letterGrade;
    private String term;             // Term 1, Term 2, etc.
    private String assessmentType;   // Test 1, Test 2, Midterm, Final
    private Timestamp recordedAt;

    // Display info for joins
    private String studentName;
    private String subjectName;
    private String teacherName;
    private String className;

    // 🔹 British scale A*, A, B, C, D, E, F
    public static String computeLetterGrade(double mark) {
        if (mark >= 90) return "A*";
        if (mark >= 80) return "A";
        if (mark >= 70) return "B";
        if (mark >= 60) return "C";
        if (mark >= 50) return "D";
        if (mark >= 40) return "E";
        return "F";
    }

    public int getGradeId() { return gradeId; }
    public void setGradeId(int gradeId) { this.gradeId = gradeId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getSubjectId() { return subjectId; }
    public void setSubjectId(int subjectId) { this.subjectId = subjectId; }

    public int getTeacherId() { return teacherId; }
    public void setTeacherId(int teacherId) { this.teacherId = teacherId; }

    public int getClassId() { return classId; }
    public void setClassId(int classId) { this.classId = classId; }

    public double getMark() { return mark; }
    public void setMark(double mark) {
        this.mark = mark;
        // auto-compute letter whenever mark is set
        this.letterGrade = computeLetterGrade(mark);
    }

    public String getLetterGrade() { return letterGrade; }
    public void setLetterGrade(String letterGrade) { this.letterGrade = letterGrade; }

    public String getTerm() { return term; }
    public void setTerm(String term) { this.term = term; }

    public String getAssessmentType() { return assessmentType; }
    public void setAssessmentType(String assessmentType) { this.assessmentType = assessmentType; }

    public Timestamp getRecordedAt() { return recordedAt; }
    public void setRecordedAt(Timestamp recordedAt) { this.recordedAt = recordedAt; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getSubjectName() { return subjectName; }
    public void setSubjectName(String subjectName) { this.subjectName = subjectName; }

    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
}
