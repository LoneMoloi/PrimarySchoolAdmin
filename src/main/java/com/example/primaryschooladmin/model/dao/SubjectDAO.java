package com.example.primaryschooladmin.model.dao;

import com.example.primaryschooladmin.model.beans.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {

    // ✅ Check if same teacher already assigned same subject
    public boolean isDuplicateAssignment(String subjectName, int teacherId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM subjects WHERE subject_name = ? AND teacher_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, subjectName);
            ps.setInt(2, teacherId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    // ✅ Get all subjects (with teacher name)
    public List<Subject> getAllSubjects() throws SQLException {
        List<Subject> list = new ArrayList<>();
        String sql = """
                SELECT s.subject_id, s.subject_name, s.teacher_id,
                       CONCAT(t.name, ' ', t.surname) AS teacher_name
                FROM subjects s
                LEFT JOIN teachers t ON s.teacher_id = t.teacher_id
                ORDER BY s.subject_name
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getInt("teacher_id"),
                        rs.getString("teacher_name")
                ));
            }
        }
        return list;
    }

    // ✅ Add new subject
    public void insertSubject(Subject s) throws SQLException {
        String sql = "INSERT INTO subjects (subject_name, teacher_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getSubjectName());
            ps.setInt(2, s.getTeacherId());
            ps.executeUpdate();
        }
    }

    // ✅ Update subject
    public void updateSubject(Subject s) throws SQLException {
        String sql = "UPDATE subjects SET subject_name=?, teacher_id=? WHERE subject_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getSubjectName());
            ps.setInt(2, s.getTeacherId());
            ps.setInt(3, s.getSubjectId());
            ps.executeUpdate();
        }
    }

    // ✅ Delete subject
    public void deleteSubject(int subjectId) throws SQLException {
        String sql = "DELETE FROM subjects WHERE subject_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, subjectId);
            ps.executeUpdate();
        }
    }

    // ✅ Get single subject by ID
    public Subject getSubjectById(int id) throws SQLException {
        String sql = "SELECT * FROM subjects WHERE subject_id=?";
        Subject s = null;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    s = new Subject();
                    s.setSubjectId(rs.getInt("subject_id"));
                    s.setSubjectName(rs.getString("subject_name"));
                    s.setTeacherId(rs.getInt("teacher_id"));
                }
            }
        }
        return s;
    }


    public List<Subject> getSubjectsByTeacher(int teacherId) throws SQLException {
        List<Subject> list = new ArrayList<>();

        String sql = "SELECT * FROM subjects WHERE teacher_id = ? ORDER BY subject_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, teacherId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Subject(
                        rs.getInt("subject_id"),
                        rs.getString("subject_name"),
                        rs.getInt("teacher_id")
                ));
            }
        }
        return list;
    }



}
