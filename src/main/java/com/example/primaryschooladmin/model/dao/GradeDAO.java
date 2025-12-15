package com.example.primaryschooladmin.model.dao;

import com.example.primaryschooladmin.model.beans.Grade;
import com.example.primaryschooladmin.model.beans.SubjectPerformance;
import com.example.primaryschooladmin.model.beans.StudentAverage;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GradeDAO {

    // ✅ List all grades with joined names
    public List<Grade> getAllGrades() throws SQLException {
        List<Grade> list = new ArrayList<>();

        String sql = """
            SELECT g.grade_id, g.student_id, g.subject_id, g.teacher_id, g.class_id,
                   g.mark, g.term, g.assessment_type, g.recorded_at, g.letter_grade,
                   s.name AS student_name, s.surname AS student_surname,
                   sub.subject_name,
                   t.name AS teacher_name, t.surname AS teacher_surname,
                   c.class_name
            FROM grades g
            JOIN students s ON g.student_id = s.student_id
            JOIN subjects sub ON g.subject_id = sub.subject_id
            LEFT JOIN teachers t ON g.teacher_id = t.teacher_id
            LEFT JOIN classrooms c ON g.class_id = c.class_id
            ORDER BY s.surname, s.name, sub.subject_name, g.term
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Grade g = new Grade();
                g.setGradeId(rs.getInt("grade_id"));
                g.setStudentId(rs.getInt("student_id"));
                g.setSubjectId(rs.getInt("subject_id"));
                g.setTeacherId(rs.getInt("teacher_id"));
                g.setClassId(rs.getInt("class_id"));
                g.setMark(rs.getDouble("mark"));  // also computes letter
                g.setLetterGrade(rs.getString("letter_grade")); // keep DB value
                g.setTerm(rs.getString("term"));
                g.setAssessmentType(rs.getString("assessment_type"));
                g.setRecordedAt(rs.getTimestamp("recorded_at"));

                String studentFullName = rs.getString("student_name") + " " + rs.getString("student_surname");
                g.setStudentName(studentFullName);
                g.setSubjectName(rs.getString("subject_name"));

                String teacherFullName = null;
                if (rs.getString("teacher_name") != null) {
                    teacherFullName = rs.getString("teacher_name") + " " + rs.getString("teacher_surname");
                }
                g.setTeacherName(teacherFullName);

                g.setClassName(rs.getString("class_name"));

                list.add(g);
            }
        }
        return list;
    }

    // ✅ Get single grade by ID
    public Grade getGradeById(int id) throws SQLException {
        String sql = """
            SELECT g.grade_id, g.student_id, g.subject_id, g.teacher_id, g.class_id,
                   g.mark, g.term, g.assessment_type, g.recorded_at, g.letter_grade,
                   s.name AS student_name, s.surname AS student_surname,
                   sub.subject_name,
                   t.name AS teacher_name, t.surname AS teacher_surname,
                   c.class_name
            FROM grades g
            JOIN students s ON g.student_id = s.student_id
            JOIN subjects sub ON g.subject_id = sub.subject_id
            LEFT JOIN teachers t ON g.teacher_id = t.teacher_id
            LEFT JOIN classrooms c ON g.class_id = c.class_id
            WHERE g.grade_id = ?
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Grade g = new Grade();
                    g.setGradeId(rs.getInt("grade_id"));
                    g.setStudentId(rs.getInt("student_id"));
                    g.setSubjectId(rs.getInt("subject_id"));
                    g.setTeacherId(rs.getInt("teacher_id"));
                    g.setClassId(rs.getInt("class_id"));
                    g.setMark(rs.getDouble("mark"));
                    g.setLetterGrade(rs.getString("letter_grade"));
                    g.setTerm(rs.getString("term"));
                    g.setAssessmentType(rs.getString("assessment_type"));
                    g.setRecordedAt(rs.getTimestamp("recorded_at"));

                    String studentFullName = rs.getString("student_name") + " " + rs.getString("student_surname");
                    g.setStudentName(studentFullName);
                    g.setSubjectName(rs.getString("subject_name"));

                    String teacherFullName = null;
                    if (rs.getString("teacher_name") != null) {
                        teacherFullName = rs.getString("teacher_name") + " " + rs.getString("teacher_surname");
                    }
                    g.setTeacherName(teacherFullName);

                    g.setClassName(rs.getString("class_name"));

                    return g;
                }
            }
        }
        return null;
    }

    // ✅ Insert grade + update average
    public void insertGrade(Grade g) throws SQLException {
        String sql = """
            INSERT INTO grades (student_id, subject_id, teacher_id, class_id, mark, term, assessment_type, letter_grade)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, g.getStudentId());
            ps.setInt(2, g.getSubjectId());
            ps.setInt(3, g.getTeacherId());
            if (g.getClassId() == 0) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, g.getClassId());
            }
            ps.setDouble(5, g.getMark());
            ps.setString(6, g.getTerm());
            ps.setString(7, g.getAssessmentType());
            ps.setString(8, g.getLetterGrade());

            ps.executeUpdate();
        }

        updateStudentAverage(g.getStudentId());
    }

    // ✅ Update grade + average
    public void updateGrade(Grade g) throws SQLException {
        String sql = """
            UPDATE grades
            SET student_id=?, subject_id=?, teacher_id=?, class_id=?, mark=?, term=?, assessment_type=?, letter_grade=?
            WHERE grade_id=?
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, g.getStudentId());
            ps.setInt(2, g.getSubjectId());
            ps.setInt(3, g.getTeacherId());
            if (g.getClassId() == 0) {
                ps.setNull(4, Types.INTEGER);
            } else {
                ps.setInt(4, g.getClassId());
            }
            ps.setDouble(5, g.getMark());
            ps.setString(6, g.getTerm());
            ps.setString(7, g.getAssessmentType());
            ps.setString(8, g.getLetterGrade());
            ps.setInt(9, g.getGradeId());

            ps.executeUpdate();
        }

        updateStudentAverage(g.getStudentId());
    }

    // ✅ Delete grade + recalc average
    public void deleteGrade(int gradeId) throws SQLException {
        Integer studentId = null;

        try (Connection conn = DBConnection.getConnection()) {
            // find student_id first
            try (PreparedStatement ps = conn.prepareStatement(
                    "SELECT student_id FROM grades WHERE grade_id=?")) {
                ps.setInt(1, gradeId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        studentId = rs.getInt("student_id");
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM grades WHERE grade_id=?")) {
                ps.setInt(1, gradeId);
                ps.executeUpdate();
            }
        }

        if (studentId != null) {
            updateStudentAverage(studentId);
        }
    }

    // ✅ Recalculate and update student's average
    private void updateStudentAverage(int studentId) throws SQLException {
        Double avg = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT AVG(mark) AS avg_mark FROM grades WHERE student_id=?")) {

            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    avg = rs.getDouble("avg_mark");
                    if (rs.wasNull()) {
                        avg = null;
                    }
                }
            }
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                     "UPDATE students SET average_grade=? WHERE student_id=?")) {

            if (avg == null) {
                ps.setNull(1, Types.DECIMAL);
            } else {
                ps.setDouble(1, avg);
            }
            ps.setInt(2, studentId);
            ps.executeUpdate();
        }
    }

    // ================================================
// NEW FEATURE: Save or Update grade (no duplicates)
// ================================================
    public void saveOrUpdateGrade(int studentId, int subjectId, int teacherId, int classId,
                                  String term, String assessmentType, double mark)
            throws SQLException {

        String findSql = """
        SELECT grade_id
        FROM grades
        WHERE student_id = ?
          AND subject_id = ?
          AND term = ?
          AND assessment_type = ?
        LIMIT 1
        """;

        String insertSql = """
        INSERT INTO grades (
            student_id, subject_id, teacher_id, class_id,
            mark, term, assessment_type, letter_grade
        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        String updateSql = """
        UPDATE grades
        SET mark = ?, letter_grade = ?
        WHERE grade_id = ?
        """;

        try (Connection conn = DBConnection.getConnection()) {

            int existingId = -1;

            // 1️⃣ Check if grade exists already (no duplicates)
            try (PreparedStatement ps = conn.prepareStatement(findSql)) {
                ps.setInt(1, studentId);
                ps.setInt(2, subjectId);
                ps.setString(3, term);
                ps.setString(4, assessmentType);

                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    existingId = rs.getInt("grade_id");
                }
            }

            // Calculate British letter grade
            String letter = calculateLetterGrade(mark);

            // 2️⃣ UPDATE existing grade
            if (existingId != -1) {
                try (PreparedStatement ps = conn.prepareStatement(updateSql)) {
                    ps.setDouble(1, mark);
                    ps.setString(2, letter);
                    ps.setInt(3, existingId);
                    ps.executeUpdate();
                }

                updateStudentAverage(studentId);
                return;
            }

            // 3️⃣ INSERT new grade
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                ps.setInt(1, studentId);
                ps.setInt(2, subjectId);
                ps.setInt(3, teacherId);

                if (classId == 0) {
                    ps.setNull(4, Types.INTEGER);
                } else {
                    ps.setInt(4, classId);
                }

                ps.setDouble(5, mark);
                ps.setString(6, term);
                ps.setString(7, assessmentType);
                ps.setString(8, letter);

                ps.executeUpdate();
            }

            updateStudentAverage(studentId);
        }
    }

    // ================================================
// Letter grade conversion (British grading scale)
// ================================================
    private String calculateLetterGrade(double mark) {
        if (mark >= 90) return "A*";
        if (mark >= 80) return "A";
        if (mark >= 70) return "B";
        if (mark >= 60) return "C";
        if (mark >= 50) return "D";
        if (mark >= 40) return "E";
        return "F";
    }

    // ================================================
    // Get grades for a specific subject taught by a teacher
    // ================================================
    public List<Grade> getGradesByTeacherAndSubject(int teacherId, int subjectId) throws SQLException {
        List<Grade> list = new ArrayList<>();

        String sql = """
            SELECT g.grade_id, g.student_id, g.subject_id, g.teacher_id, g.class_id,
                   g.mark, g.term, g.assessment_type, g.recorded_at, g.letter_grade,
                   s.name AS student_name, s.surname AS student_surname,
                   sub.subject_name,
                   c.class_name
            FROM grades g
            JOIN students s ON g.student_id = s.student_id
            JOIN subjects sub ON g.subject_id = sub.subject_id
            LEFT JOIN classrooms c ON g.class_id = c.class_id
            WHERE g.teacher_id = ? AND g.subject_id = ?
            ORDER BY s.surname, s.name, g.term, g.assessment_type
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            ps.setInt(2, subjectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Grade g = new Grade();
                    g.setGradeId(rs.getInt("grade_id"));
                    g.setStudentId(rs.getInt("student_id"));
                    g.setSubjectId(rs.getInt("subject_id"));
                    g.setTeacherId(rs.getInt("teacher_id"));
                    g.setClassId(rs.getInt("class_id"));
                    g.setMark(rs.getDouble("mark"));
                    g.setLetterGrade(rs.getString("letter_grade"));
                    g.setTerm(rs.getString("term"));
                    g.setAssessmentType(rs.getString("assessment_type"));
                    g.setRecordedAt(rs.getTimestamp("recorded_at"));

                    String studentFullName = rs.getString("student_name") + " " + rs.getString("student_surname");
                    g.setStudentName(studentFullName);
                    g.setSubjectName(rs.getString("subject_name"));
                    g.setClassName(rs.getString("class_name"));

                    list.add(g);
                }
            }
        }
        return list;
    }

    // ================================================
    // Get subject performance statistics for a teacher's subject
    // ================================================
    public SubjectPerformance getSubjectPerformance(int teacherId, int subjectId) throws SQLException {
        String sql = """
            SELECT 
                s.subject_id,
                s.subject_name,
                AVG(g.mark) AS avg_mark,
                COUNT(DISTINCT g.student_id) AS student_count,
                COUNT(g.grade_id) AS grade_count,
                MAX(g.mark) AS max_mark,
                MIN(g.mark) AS min_mark
            FROM subjects s
            LEFT JOIN grades g ON s.subject_id = g.subject_id AND g.teacher_id = ?
            WHERE s.subject_id = ? AND s.teacher_id = ?
            GROUP BY s.subject_id, s.subject_name
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, teacherId);
            ps.setInt(2, subjectId);
            ps.setInt(3, teacherId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    SubjectPerformance perf = new SubjectPerformance();
                    perf.setSubjectId(rs.getInt("subject_id"));
                    perf.setSubjectName(rs.getString("subject_name"));
                    double avg = rs.getDouble("avg_mark");
                    if (rs.wasNull()) {
                        avg = 0.0;
                    }
                    perf.setAverageMark(avg);
                    return perf;
                }
            }
        }
        return null;
    }

    // ================================================
    // Get top performing student in a subject
    // ================================================
    public StudentAverage getTopStudentInSubject(int teacherId, int subjectId) throws SQLException {
        String sql = """
            SELECT 
                s.student_id,
                CONCAT(s.name, ' ', s.surname) AS student_name,
                AVG(g.mark) AS average_mark,
                COUNT(g.grade_id) AS grade_count
            FROM students s
            JOIN grades g ON s.student_id = g.student_id
            WHERE g.subject_id = ? AND g.teacher_id = ?
            GROUP BY s.student_id, s.name, s.surname
            ORDER BY average_mark DESC
            LIMIT 1
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, subjectId);
            ps.setInt(2, teacherId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    StudentAverage top = new StudentAverage();
                    top.setStudentId(rs.getInt("student_id"));
                    top.setStudentName(rs.getString("student_name"));
                    top.setAverageMark(rs.getDouble("average_mark"));
                    return top;
                }
            }
        }
        return null;
    }

    // ================================================
    // Get grades for a specific student in a subject
    // ================================================
    public List<Grade> getStudentGradesInSubject(int studentId, int subjectId) throws SQLException {
        List<Grade> list = new ArrayList<>();

        String sql = """
            SELECT g.grade_id, g.student_id, g.subject_id, g.teacher_id, g.class_id,
                   g.mark, g.term, g.assessment_type, g.recorded_at, g.letter_grade,
                   s.name AS student_name, s.surname AS student_surname,
                   sub.subject_name,
                   c.class_name
            FROM grades g
            JOIN students s ON g.student_id = s.student_id
            JOIN subjects sub ON g.subject_id = sub.subject_id
            LEFT JOIN classrooms c ON g.class_id = c.class_id
            WHERE g.student_id = ? AND g.subject_id = ?
            ORDER BY g.term, g.assessment_type
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, subjectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Grade g = new Grade();
                    g.setGradeId(rs.getInt("grade_id"));
                    g.setStudentId(rs.getInt("student_id"));
                    g.setSubjectId(rs.getInt("subject_id"));
                    g.setTeacherId(rs.getInt("teacher_id"));
                    g.setClassId(rs.getInt("class_id"));
                    g.setMark(rs.getDouble("mark"));
                    g.setLetterGrade(rs.getString("letter_grade"));
                    g.setTerm(rs.getString("term"));
                    g.setAssessmentType(rs.getString("assessment_type"));
                    g.setRecordedAt(rs.getTimestamp("recorded_at"));

                    String studentFullName = rs.getString("student_name") + " " + rs.getString("student_surname");
                    g.setStudentName(studentFullName);
                    g.setSubjectName(rs.getString("subject_name"));
                    g.setClassName(rs.getString("class_name"));

                    list.add(g);
                }
            }
        }
        return list;
    }

    // ✅ Get all grades for one student (with subject, class, teacher names)
    public List<Grade> getGradesForStudent(int studentId) throws SQLException {
        List<Grade> list = new ArrayList<>();

        String sql = """
        SELECT g.grade_id, g.student_id, g.subject_id, g.teacher_id, g.class_id,
               g.mark, g.term, g.assessment_type, g.recorded_at, g.letter_grade,
               s.name  AS student_name,
               s.surname AS student_surname,
               sub.subject_name,
               t.name  AS teacher_name,
               t.surname AS teacher_surname,
               c.class_name
        FROM grades g
        JOIN students s   ON g.student_id = s.student_id
        JOIN subjects sub ON g.subject_id = sub.subject_id
        LEFT JOIN teachers t   ON g.teacher_id = t.teacher_id
        LEFT JOIN classrooms c ON g.class_id = c.class_id
        WHERE g.student_id = ?
        ORDER BY sub.subject_name, g.term, g.assessment_type
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Grade g = new Grade();
                    g.setGradeId(rs.getInt("grade_id"));
                    g.setStudentId(rs.getInt("student_id"));
                    g.setSubjectId(rs.getInt("subject_id"));
                    g.setTeacherId(rs.getInt("teacher_id"));
                    g.setClassId(rs.getInt("class_id"));
                    g.setMark(rs.getDouble("mark"));
                    g.setLetterGrade(rs.getString("letter_grade"));
                    g.setTerm(rs.getString("term"));
                    g.setAssessmentType(rs.getString("assessment_type"));
                    g.setRecordedAt(rs.getTimestamp("recorded_at"));

                    String studentFullName =
                            rs.getString("student_name") + " " + rs.getString("student_surname");
                    g.setStudentName(studentFullName);
                    g.setSubjectName(rs.getString("subject_name"));

                    String teacherFullName = null;
                    if (rs.getString("teacher_name") != null) {
                        teacherFullName =
                                rs.getString("teacher_name") + " " + rs.getString("teacher_surname");
                    }
                    g.setTeacherName(teacherFullName);

                    g.setClassName(rs.getString("class_name"));

                    list.add(g);
                }
            }
        }
        return list;
    }


}
