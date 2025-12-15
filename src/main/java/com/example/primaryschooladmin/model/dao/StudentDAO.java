package com.example.primaryschooladmin.model.dao;

import com.example.primaryschooladmin.model.beans.Student;
import com.example.primaryschooladmin.model.beans.TeacherStudentView;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY name";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getString("birth_cert_no"),
                        rs.getString("gender"),
                        rs.getDate("dob"),
                        rs.getString("address"),
                        rs.getString("guardian_name"),
                        rs.getString("guardian_contact"),
                        rs.getString("guardian_email"),
                        rs.getDate("registration_date"),
                        rs.getString("status"),
                        rs.getInt("class_id"),
                        rs.getDouble("average_grade")
                ));
            }
        }
        return list;
    }

    public void insertStudent(Student s) throws SQLException {
        String sql = """
                INSERT INTO students (name, surname, birth_cert_no, gender, dob, address,
                guardian_name, guardian_contact, guardian_email, class_id)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getSurname());
            ps.setString(3, s.getBirthCertNo());
            ps.setString(4, s.getGender());
            ps.setDate(5, s.getDob());
            ps.setString(6, s.getAddress());
            ps.setString(7, s.getGuardianName());
            ps.setString(8, s.getGuardianContact());
            ps.setString(9, s.getGuardianEmail());
            ps.setInt(10, s.getClassId());
            ps.executeUpdate();
        }
    }

    public void deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ✅ NEW: Update student record
    public void updateStudent(Student s) throws SQLException {
        String sql = """
                UPDATE students
                SET name=?, surname=?, gender=?, dob=?, address=?, guardian_name=?,
                    guardian_contact=?, guardian_email=?, class_id=?, status=?, average_grade=?
                WHERE student_id=?
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getSurname());
            ps.setString(3, s.getGender());
            ps.setDate(4, s.getDob());
            ps.setString(5, s.getAddress());
            ps.setString(6, s.getGuardianName());
            ps.setString(7, s.getGuardianContact());
            ps.setString(8, s.getGuardianEmail());
            ps.setInt(9, s.getClassId());
            ps.setString(10, s.getStatus());
            ps.setDouble(11, s.getAverageGrade());
            ps.setInt(12, s.getStudentId());

            ps.executeUpdate();
        }
    }

    // Get one student (for report)
    public Student getStudentById(int studentId) throws SQLException {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();
                    s.setStudentId(rs.getInt("student_id"));
                    s.setName(rs.getString("name"));
                    s.setSurname(rs.getString("surname"));
                    s.setGender(rs.getString("gender"));
                    s.setDob(rs.getDate("dob"));
                    s.setAddress(rs.getString("address"));
                    s.setGuardianName(rs.getString("guardian_name"));
                    s.setGuardianContact(rs.getString("guardian_contact"));
                    s.setGuardianEmail(rs.getString("guardian_email"));
                    s.setClassId(rs.getInt("class_id"));
                    s.setAverageGrade(rs.getDouble("average_grade"));
                    return s;
                }
            }
        }
        return null;
    }

    // For parent portal (using parent_student)

    public List<Student> getStudentsByParent(int parentUserId) throws SQLException {
        List<Student> students = new ArrayList<>();

        String sql = """
        SELECT s.*
        FROM students s
        JOIN parent_student ps ON s.student_id = ps.student_id
        WHERE ps.parent_id = ?
        ORDER BY s.name
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, parentUserId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getString("surname"),
                        rs.getString("gender"),
                        rs.getDate("dob"),
                        rs.getString("address"),
                        rs.getString("guardian_name"),
                        rs.getString("guardian_contact"),
                        rs.getString("guardian_email"),
                        rs.getInt("class_id"),
                        rs.getBigDecimal("average_grade")
                ));
            }
        }
        return students;
    }

    public List<Student> getStudentsByTeacher(int teacherId) throws SQLException {
        List<Student> list = new ArrayList<>();

        String sql = """
        SELECT s.*
        FROM students s
        JOIN grades g ON s.student_id = g.student_id
        JOIN subjects subj ON g.subject_id = subj.subject_id
        WHERE subj.teacher_id = ?
        GROUP BY s.student_id
        ORDER BY student_name
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, teacherId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student st = new Student(
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getString("surname"),
                            rs.getString("gender"),
                            rs.getDate("dob"),
                            rs.getString("parent_contact"),
                            rs.getString("address"),
                            rs.getString("class_name")
                    );
                    list.add(st);
                }
            }
        }

        return list;
    }

    public List<Student> getStudentsBySubject(int subjectId) throws SQLException {
        List<Student> list = new ArrayList<>();

        String sql = """
        SELECT s.*
        FROM students s
        JOIN grades g ON s.student_id = g.student_id
        WHERE g.subject_id = ?
        GROUP BY s.student_id
        ORDER BY s.name, s.surname
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, subjectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    Student st = new Student(
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getString("surname"),
                            rs.getString("birth_cert_no"),
                            rs.getString("gender"),
                            rs.getDate("dob"),
                            rs.getString("address"),
                            rs.getString("guardian_name"),
                            rs.getString("guardian_contact"),
                            rs.getString("guardian_email"),
                            rs.getDate("registration_date"),
                            rs.getString("status"),
                            rs.getInt("class_id"),
                            rs.getDouble("average_grade")
                    );

                    list.add(st);
                }
            }
        }

        return list;
    }

    // Returns students that a given teacher teaches for a given subject
    // Shows all students who have grades in this subject OR all students in classes
    // where at least one student has been graded in this subject
    public List<TeacherStudentView> getStudentsForTeacherAndSubject(int teacherId, int subjectId) throws SQLException {
        List<TeacherStudentView> list = new ArrayList<>();

        // First, get all students who have grades in this subject
        // Then, also include students from the same classes (to show all potential students)
        String sql = """
        SELECT DISTINCT
            s.student_id,
            CONCAT(s.name, ' ', s.surname) AS student_name,
            c.class_id,
            c.class_name,
            s.guardian_name,
            s.guardian_contact,
            s.average_grade,
            (SELECT AVG(g2.mark) 
             FROM grades g2 
             WHERE g2.student_id = s.student_id 
               AND g2.subject_id = ?) AS subject_average
        FROM students s
        JOIN classrooms c ON s.class_id = c.class_id
        WHERE s.class_id IN (
            -- Get classes that have students with grades in this subject
            SELECT DISTINCT s2.class_id
            FROM students s2
            JOIN grades g ON g.student_id = s2.student_id
            JOIN subjects subj ON subj.subject_id = g.subject_id
            WHERE subj.teacher_id = ? AND subj.subject_id = ?
        )
        OR s.student_id IN (
            -- Also include students who already have grades in this subject
            SELECT DISTINCT g.student_id
            FROM grades g
            JOIN subjects subj ON subj.subject_id = g.subject_id
            WHERE subj.teacher_id = ? AND subj.subject_id = ?
        )
        ORDER BY s.name, s.surname
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, subjectId); // for subject_average subquery
            ps.setInt(2, teacherId);
            ps.setInt(3, subjectId);
            ps.setInt(4, teacherId);
            ps.setInt(5, subjectId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TeacherStudentView v = new TeacherStudentView();
                    v.setStudentId(rs.getInt("student_id"));
                    v.setStudentName(rs.getString("student_name"));
                    v.setClassId(rs.getInt("class_id"));
                    v.setClassName(rs.getString("class_name"));
                    v.setGuardianName(rs.getString("guardian_name"));
                    v.setGuardianContact(rs.getString("guardian_contact"));
                    v.setAverageGrade(rs.getDouble("subject_average")); // Use subject-specific average
                    list.add(v);
                }
            }
        }

        return list;
    }

    public List<Student> getStudentsByParentUserId(int parentUserId) throws SQLException {

        List<Student> list = new ArrayList<>();

        String sql = """
        SELECT s.*
        FROM students s
        JOIN parent_student ps ON ps.student_id = s.student_id
        WHERE ps.parent_id = ?
        ORDER BY s.name, s.surname
    """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, parentUserId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Student st = new Student(
                            rs.getInt("student_id"),
                            rs.getString("name"),
                            rs.getString("surname"),
                            rs.getString("birth_cert_no"),
                            rs.getString("gender"),
                            rs.getDate("dob"),
                            rs.getString("address"),
                            rs.getString("guardian_name"),
                            rs.getString("guardian_contact"),
                            rs.getString("guardian_email"),
                            rs.getDate("registration_date"),
                            rs.getString("status"),
                            rs.getInt("class_id"),
                            rs.getDouble("average_grade")
                    );
                    list.add(st);
                }
            }
        }

        return list;
    }



}
