package com.example.primaryschooladmin.model.dao;

import com.example.primaryschooladmin.model.beans.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportsDAO {

    // ---------- SUMMARY COUNTS (not filtered) ----------
    public SummaryCounts getSummaryCounts() throws SQLException {
        String sql = """
            SELECT
              (SELECT COUNT(*) FROM students)   AS total_students,
              (SELECT COUNT(*) FROM teachers)   AS total_teachers,
              (SELECT COUNT(*) FROM classrooms) AS total_classes,
              (SELECT COUNT(DISTINCT TRIM(subject_name)) FROM subjects) AS total_subjects
            """;

        SummaryCounts counts = new SummaryCounts();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                counts.setTotalStudents(rs.getInt("total_students"));
                counts.setTotalTeachers(rs.getInt("total_teachers"));
                counts.setTotalClasses(rs.getInt("total_classes"));
                counts.setTotalSubjects(rs.getInt("total_subjects"));
            }
        }

        return counts;
    }

    // Helper to add WHERE filters for grades table
    private int bindGradeFilters(StringBuilder sql,
                                 PreparedStatement ps,
                                 String term,
                                 Integer classId,
                                 Integer subjectId,
                                 int startIndex) throws SQLException {

        int idx = startIndex;

        if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
            sql.append(" AND g.term = ?");
            ps.setString(idx++, term);
        }
        if (classId != null && classId > 0) {
            sql.append(" AND g.class_id = ?");
            ps.setInt(idx++, classId);
        }
        if (subjectId != null && subjectId > 0) {
            sql.append(" AND g.subject_id = ?");
            ps.setInt(idx++, subjectId);
        }
        return idx;
    }

    // ---------- OVERALL AVERAGE ----------
    public Double getOverallAverageMark(String term,
                                        Integer classId,
                                        Integer subjectId) throws SQLException {

        StringBuilder sql = new StringBuilder("SELECT AVG(g.mark) AS avg_mark FROM grades g WHERE 1=1");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString(), ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY)) {

            int idx = bindGradeFilters(sql, ps, term, classId, subjectId, 1);
            // need to re-prepare because SQL string changed
        }

        // Re-prepare with final SQL
        StringBuilder finalSql = new StringBuilder("SELECT AVG(g.mark) AS avg_mark FROM grades g WHERE 1=1");
        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(finalSql.toString());
            int idx = bindGradeFilters(finalSql, ps, term, classId, subjectId, 1);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double avg = rs.getDouble("avg_mark");
                    if (rs.wasNull()) return null;
                    return avg;
                }
            }
        }
        return null;
    }

    // ---------- LETTER DISTRIBUTION ----------
    public List<LetterStatistic> getLetterDistribution(String term,
                                                       Integer classId,
                                                       Integer subjectId) throws SQLException {

        List<LetterStatistic> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT g.letter_grade, COUNT(*) AS cnt
            FROM grades g
            WHERE g.letter_grade IS NOT NULL
            """);

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(sql.toString());

            int idx = bindGradeFilters(sql, ps, term, classId, subjectId, 1);

            // rebuild with completed SQL
        }

        StringBuilder finalSql = new StringBuilder("""
            SELECT g.letter_grade, COUNT(*) AS cnt
            FROM grades g
            WHERE g.letter_grade IS NOT NULL
            """);

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(finalSql.toString());
            int idx = bindGradeFilters(finalSql, ps, term, classId, subjectId, 1);

            // add GROUP BY / ORDER after filters
            String grouped = finalSql.append("""
                GROUP BY g.letter_grade
                ORDER BY FIELD(g.letter_grade, 'A*','A','B','C','D','E','F')
                """).toString();

            ps = conn.prepareStatement(grouped);
            idx = bindGradeFilters(new StringBuilder("WHERE 1=1"), ps, term, classId, subjectId, 1);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new LetterStatistic(
                            rs.getString("letter_grade"),
                            rs.getLong("cnt")
                    ));
                }
            }
        }

        return list;
    }

    // ---------- CLASS AVERAGES ----------
    public List<ClassPerformance> getClassAverages(String term,
                                                   Integer classId,
                                                   Integer subjectId) throws SQLException {

        List<ClassPerformance> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT c.class_id, c.class_name, AVG(g.mark) AS avg_mark
            FROM classrooms c
            LEFT JOIN grades g ON c.class_id = g.class_id
            WHERE 1=1
            """);

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            int idx = 1;

            if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
                sql.append(" AND g.term = ?");
            }
            if (classId != null && classId > 0) {
                sql.append(" AND c.class_id = ?");
            }
            if (subjectId != null && subjectId > 0) {
                sql.append(" AND g.subject_id = ?");
            }

            // rebuild with GROUP BY
            String finalSql = sql.append(" GROUP BY c.class_id, c.class_name ORDER BY c.class_name").toString();
            ps = conn.prepareStatement(finalSql);

            if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
                ps.setString(idx++, term);
            }
            if (classId != null && classId > 0) {
                ps.setInt(idx++, classId);
            }
            if (subjectId != null && subjectId > 0) {
                ps.setInt(idx++, subjectId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    double avg = rs.getDouble("avg_mark");
                    if (rs.wasNull()) avg = 0.0;
                    list.add(new ClassPerformance(
                            rs.getInt("class_id"),
                            rs.getString("class_name"),
                            avg
                    ));
                }
            }
        }

        return list;
    }

    // ---------- SUBJECT AVERAGES ----------
    public List<SubjectPerformance> getSubjectAverages(String term,
                                                       Integer classId,
                                                       Integer subjectId) throws SQLException {

        List<SubjectPerformance> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT s.subject_id, s.subject_name, AVG(g.mark) AS avg_mark
            FROM subjects s
            LEFT JOIN grades g ON s.subject_id = g.subject_id
            WHERE 1=1
            """);

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement ps;
            int idx = 1;

            if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
                sql.append(" AND g.term = ?");
            }
            if (classId != null && classId > 0) {
                sql.append(" AND g.class_id = ?");
            }
            if (subjectId != null && subjectId > 0) {
                sql.append(" AND s.subject_id = ?");
            }

            String finalSql = sql.append(" GROUP BY s.subject_id, s.subject_name ORDER BY s.subject_name").toString();
            ps = conn.prepareStatement(finalSql);

            if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
                ps.setString(idx++, term);
            }
            if (classId != null && classId > 0) {
                ps.setInt(idx++, classId);
            }
            if (subjectId != null && subjectId > 0) {
                ps.setInt(idx++, subjectId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    double avg = rs.getDouble("avg_mark");
                    if (rs.wasNull()) avg = 0.0;
                    list.add(new SubjectPerformance(
                            rs.getInt("subject_id"),
                            rs.getString("subject_name"),
                            avg
                    ));
                }
            }
        }

        return list;
    }

    // ---------- TOP STUDENTS ----------
    public List<StudentAverage> getTopStudents(int limit,
                                               String term,
                                               Integer classId,
                                               Integer subjectId) throws SQLException {

        List<StudentAverage> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT g.student_id,
                   CONCAT(s.name, ' ', s.surname) AS full_name,
                   AVG(g.mark) AS avg_mark
            FROM grades g
            JOIN students s ON g.student_id = s.student_id
            WHERE 1=1
            """);

        if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
            sql.append(" AND g.term = ?");
        }
        if (classId != null && classId > 0) {
            sql.append(" AND g.class_id = ?");
        }
        if (subjectId != null && subjectId > 0) {
            sql.append(" AND g.subject_id = ?");
        }

        sql.append("""
            GROUP BY g.student_id, s.name, s.surname
            ORDER BY avg_mark DESC
            LIMIT ?
            """);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
                ps.setString(idx++, term);
            }
            if (classId != null && classId > 0) {
                ps.setInt(idx++, classId);
            }
            if (subjectId != null && subjectId > 0) {
                ps.setInt(idx++, subjectId);
            }
            ps.setInt(idx, limit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new StudentAverage(
                            rs.getInt("student_id"),
                            rs.getString("full_name"),
                            rs.getDouble("avg_mark")
                    ));
                }
            }
        }

        return list;
    }

    // ---------- AT-RISK STUDENTS ----------
    public List<StudentAverage> getAtRiskStudents(double threshold,
                                                  String term,
                                                  Integer classId,
                                                  Integer subjectId) throws SQLException {

        List<StudentAverage> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT g.student_id,
                   CONCAT(s.name, ' ', s.surname) AS full_name,
                   AVG(g.mark) AS avg_mark
            FROM grades g
            JOIN students s ON g.student_id = s.student_id
            WHERE 1=1
            """);

        if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
            sql.append(" AND g.term = ?");
        }
        if (classId != null && classId > 0) {
            sql.append(" AND g.class_id = ?");
        }
        if (subjectId != null && subjectId > 0) {
            sql.append(" AND g.subject_id = ?");
        }

        sql.append("""
            GROUP BY g.student_id, s.name, s.surname
            HAVING avg_mark < ?
            ORDER BY avg_mark ASC
            """);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
                ps.setString(idx++, term);
            }
            if (classId != null && classId > 0) {
                ps.setInt(idx++, classId);
            }
            if (subjectId != null && subjectId > 0) {
                ps.setInt(idx++, subjectId);
            }
            ps.setDouble(idx, threshold);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new StudentAverage(
                            rs.getInt("student_id"),
                            rs.getString("full_name"),
                            rs.getDouble("avg_mark")
                    ));
                }
            }
        }

        return list;
    }

    // ---------- TERM AVERAGES ----------
    public List<TermAverage> getTermAverages(String term,
                                             Integer classId,
                                             Integer subjectId) throws SQLException {

        List<TermAverage> list = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
            SELECT g.term, AVG(g.mark) AS avg_mark
            FROM grades g
            WHERE g.term IS NOT NULL
            """);

        if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
            sql.append(" AND g.term = ?");
        }
        if (classId != null && classId > 0) {
            sql.append(" AND g.class_id = ?");
        }
        if (subjectId != null && subjectId > 0) {
            sql.append(" AND g.subject_id = ?");
        }

        sql.append(" GROUP BY g.term ORDER BY g.term");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int idx = 1;
            if (term != null && !term.isBlank() && !"ALL".equalsIgnoreCase(term)) {
                ps.setString(idx++, term);
            }
            if (classId != null && classId > 0) {
                ps.setInt(idx++, classId);
            }
            if (subjectId != null && subjectId > 0) {
                ps.setInt(idx++, subjectId);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new TermAverage(
                            rs.getString("term"),
                            rs.getDouble("avg_mark")
                    ));
                }
            }
        }

        return list;
    }

    // ---------- JSON escaping helper ----------
    private String esc(String s) {
        if (s == null) return "";
        return s.replace("\"", "\\\"");
    }

    // Build JSON string for AJAX response
    public String buildJson(Double overallAverage,
                            List<LetterStatistic> letterStats,
                            List<ClassPerformance> classAverages,
                            List<SubjectPerformance> subjectAverages,
                            List<StudentAverage> topStudents,
                            List<StudentAverage> atRiskStudents,
                            List<TermAverage> termAverages) {

        StringBuilder sb = new StringBuilder();
        sb.append("{");

        // overallAverage
        sb.append("\"overallAverage\":");
        sb.append(overallAverage == null ? "null" : overallAverage);
        sb.append(",");

        // letterStats
        sb.append("\"letterStats\":[");
        for (int i = 0; i < letterStats.size(); i++) {
            LetterStatistic ls = letterStats.get(i);
            sb.append("{\"letterGrade\":\"").append(esc(ls.getLetterGrade()))
                    .append("\",\"count\":").append(ls.getCount()).append("}");
            if (i < letterStats.size() - 1) sb.append(",");
        }
        sb.append("},");

        // classAverages
        sb.append("\"classAverages\":[");
        for (int i = 0; i < classAverages.size(); i++) {
            ClassPerformance c = classAverages.get(i);
            sb.append("{\"className\":\"").append(esc(c.getClassName()))
                    .append("\",\"averageMark\":").append(c.getAverageMark()).append("}");
            if (i < classAverages.size() - 1) sb.append(",");
        }
        sb.append("},");

        // subjectAverages
        sb.append("\"subjectAverages\":[");
        for (int i = 0; i < subjectAverages.size(); i++) {
            SubjectPerformance s = subjectAverages.get(i);
            sb.append("{\"subjectName\":\"").append(esc(s.getSubjectName()))
                    .append("\",\"averageMark\":").append(s.getAverageMark()).append("}");
            if (i < subjectAverages.size() - 1) sb.append(",");
        }
        sb.append("},");

        // topStudents
        sb.append("\"topStudents\":[");
        for (int i = 0; i < topStudents.size(); i++) {
            StudentAverage s = topStudents.get(i);
            sb.append("{\"studentName\":\"").append(esc(s.getStudentName()))
                    .append("\",\"averageMark\":").append(s.getAverageMark()).append("}");
            if (i < topStudents.size() - 1) sb.append(",");
        }
        sb.append("},");

        // atRiskStudents
        sb.append("\"atRiskStudents\":[");
        for (int i = 0; i < atRiskStudents.size(); i++) {
            StudentAverage s = atRiskStudents.get(i);
            sb.append("{\"studentName\":\"").append(esc(s.getStudentName()))
                    .append("\",\"averageMark\":").append(s.getAverageMark()).append("}");
            if (i < atRiskStudents.size() - 1) sb.append(",");
        }
        sb.append("},");

        // termAverages
        sb.append("\"termAverages\":[");
        for (int i = 0; i < termAverages.size(); i++) {
            TermAverage t = termAverages.get(i);
            sb.append("{\"term\":\"").append(esc(t.getTerm()))
                    .append("\",\"averageMark\":").append(t.getAverageMark()).append("}");
            if (i < termAverages.size() - 1) sb.append(",");
        }
        sb.append("]");

        sb.append("}");
        return sb.toString();
    }
}
