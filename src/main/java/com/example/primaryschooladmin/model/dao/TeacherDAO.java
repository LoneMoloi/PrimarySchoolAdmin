package com.example.primaryschooladmin.model.dao;

import com.example.primaryschooladmin.model.beans.Teacher;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {

    public List<Teacher> getAllTeachers() throws SQLException {
        List<Teacher> teachers = new ArrayList<>();
        String sql = "SELECT * FROM teachers ORDER BY name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                teachers.add(new Teacher(
                        rs.getInt("teacher_id"),
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getString("gender"),
                        rs.getDate("dob"),
                        rs.getString("contact_no"),
                        rs.getString("address"),
                        rs.getString("qualifications"),
                        rs.getDate("join_date")
                ));
            }
        }
        return teachers;
    }

    public void insertTeacher(Teacher t) throws SQLException {
        String sql = """
                INSERT INTO teachers (user_id, name, surname, gender, dob, contact_no, address, qualifications, join_date)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, t.getUserId());
            ps.setString(2, t.getName());
            ps.setString(3, t.getSurname());
            ps.setString(4, t.getGender());
            ps.setDate(5, t.getDob());
            ps.setString(6, t.getContactNo());
            ps.setString(7, t.getAddress());
            ps.setString(8, t.getQualifications());
            ps.setDate(9, t.getJoinDate());
            ps.executeUpdate();
        }
    }

    // ⭐ NEW: creates user + teacher in ONE go
    public void insertTeacherWithUser(Teacher t, String username, String password, String email) throws SQLException {

        String insertUserSql = """
            INSERT INTO users (username, password, role, email)
            VALUES (?, ?, 'TEACHER', ?)
            """;

        String insertTeacherSql = """
            INSERT INTO teachers (user_id, name, surname, gender, dob, contact_no, address, qualifications, join_date)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (
                    PreparedStatement psUser = conn.prepareStatement(insertUserSql, Statement.RETURN_GENERATED_KEYS);
            ) {
                // 1️⃣ Insert into users
                psUser.setString(1, username);
                psUser.setString(2, password); // (you can later hash it)
                psUser.setString(3, email);
                psUser.executeUpdate();

                int newUserId;
                try (ResultSet rs = psUser.getGeneratedKeys()) {
                    if (rs.next()) {
                        newUserId = rs.getInt(1);
                    } else {
                        throw new SQLException("Failed to get generated user_id for teacher.");
                    }
                }

                // 2️⃣ Insert into teachers with that user_id
                try (PreparedStatement psTeacher = conn.prepareStatement(insertTeacherSql)) {
                    psTeacher.setInt(1, newUserId);
                    psTeacher.setString(2, t.getName());
                    psTeacher.setString(3, t.getSurname());
                    psTeacher.setString(4, t.getGender());

                    if (t.getDob() != null) {
                        psTeacher.setDate(5, t.getDob());
                    } else {
                        psTeacher.setNull(5, Types.DATE);
                    }

                    psTeacher.setString(6, t.getContactNo());
                    psTeacher.setString(7, t.getAddress());
                    psTeacher.setString(8, t.getQualifications());

                    if (t.getJoinDate() != null) {
                        psTeacher.setDate(9, t.getJoinDate());
                    } else {
                        psTeacher.setNull(9, Types.DATE);
                    }

                    psTeacher.executeUpdate();
                }

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    // ⭐ NEW: Fetch a single teacher by ID
    public Teacher getTeacherById(int id) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE teacher_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Teacher(
                            rs.getInt("teacher_id"),
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("surname"),
                            rs.getString("gender"),
                            rs.getDate("dob"),
                            rs.getString("contact_no"),
                            rs.getString("address"),
                            rs.getString("qualifications"),
                            rs.getDate("join_date")
                    );
                }
            }
        }
        return null;
    }

    public void deleteTeacher(int id) throws SQLException {
        String sql = "DELETE FROM teachers WHERE teacher_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ✅ NEW: Update teacher record
    public void updateTeacher(Teacher t) throws SQLException {
        String sql = """
                UPDATE teachers
                SET name=?, surname=?, gender=?, dob=?, contact_no=?, address=?, qualifications=?, join_date=?
                WHERE teacher_id=?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getName());
            ps.setString(2, t.getSurname());
            ps.setString(3, t.getGender());
            ps.setDate(4, t.getDob());
            ps.setString(5, t.getContactNo());
            ps.setString(6, t.getAddress());
            ps.setString(7, t.getQualifications());
            ps.setDate(8, t.getJoinDate());
            ps.setInt(9, t.getTeacherId());

            ps.executeUpdate();
        }
    }


    public Teacher findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM teachers WHERE user_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Teacher(
                            rs.getInt("teacher_id"),
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("surname"),
                            rs.getString("gender"),
                            rs.getDate("dob"),
                            rs.getString("contact_no"),
                            rs.getString("address"),
                            rs.getString("qualifications"),
                            rs.getDate("join_date")
                    );
                }
            }
        }
        return null;
    }

}
