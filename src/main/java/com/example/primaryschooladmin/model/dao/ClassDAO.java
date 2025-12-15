package com.example.primaryschooladmin.model.dao;

import com.example.primaryschooladmin.model.beans.SchoolClass;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassDAO {

    // ✅ Get all classes
    public List<SchoolClass> getAllClasses() throws SQLException {
        List<SchoolClass> list = new ArrayList<>();
        String sql = "SELECT * FROM classrooms ORDER BY year, class_name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new SchoolClass(
                        rs.getInt("class_id"),
                        rs.getString("class_name"),
                        rs.getInt("year")
                ));
            }
        }
        return list;
    }

    // ✅ Insert a new class
    public void insertClass(SchoolClass schoolClass) throws SQLException {
        String sql = "INSERT INTO classrooms (class_name, year) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, schoolClass.getClassName());
            ps.setInt(2, schoolClass.getYear());
            ps.executeUpdate();
        }
    }

    // ✅ Delete class
    public void deleteClass(int id) throws SQLException {
        String sql = "DELETE FROM classrooms WHERE class_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ✅ Get class by ID
    public SchoolClass getClassById(int id) throws SQLException {
        String sql = "SELECT * FROM classrooms WHERE class_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new SchoolClass(
                        rs.getInt("class_id"),
                        rs.getString("class_name"),
                        rs.getInt("year")
                );
            }
        }
        return null;
    }

    // ✅ Update class info
    public void updateClass(SchoolClass schoolClass) throws SQLException {
        String sql = "UPDATE classrooms SET class_name=?, year=? WHERE class_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, schoolClass.getClassName());
            ps.setInt(2, schoolClass.getYear());
            ps.setInt(3, schoolClass.getClassId());
            ps.executeUpdate();
        }
    }
}
