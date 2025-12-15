package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.Student;
import com.example.primaryschooladmin.model.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/StudentController")
public class StudentController extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "edit" -> editStudent(request, response);
                case "delete" -> deleteStudent(request, response);
                default -> listStudents(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String action = request.getParameter("action");
            if ("insert".equals(action)) insertStudent(request, response);
            else if ("update".equals(action)) updateStudent(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void listStudents(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<Student> studentList = studentDAO.getAllStudents();
        request.setAttribute("studentList", studentList);
        request.getRequestDispatcher("students.jsp").forward(request, response);
    }

    private void insertStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        Student s = new Student();
        s.setName(request.getParameter("name"));
        s.setSurname(request.getParameter("surname"));
        s.setBirthCertNo(request.getParameter("birthCertNo"));
        s.setGender(request.getParameter("gender"));
        s.setDob(Date.valueOf(request.getParameter("dob")));
        s.setAddress(request.getParameter("address"));
        s.setGuardianName(request.getParameter("guardianName"));
        s.setGuardianContact(request.getParameter("guardianContact"));
        s.setGuardianEmail(request.getParameter("guardianEmail"));
        s.setClassId(Integer.parseInt(request.getParameter("classId")));
        s.setStatus(request.getParameter("status")); // default Active

        studentDAO.insertStudent(s);
        response.sendRedirect("StudentController");
    }

    private void deleteStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        studentDAO.deleteStudent(id);
        response.sendRedirect("StudentController");
    }

    private void editStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Student s = studentDAO.getAllStudents().stream()
                .filter(st -> st.getStudentId() == id)
                .findFirst()
                .orElse(null);

        request.setAttribute("studentItem", s);
        request.getRequestDispatcher("edit-student.jsp").forward(request, response);
    }

    private void updateStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        Student s = new Student();

        s.setStudentId(Integer.parseInt(request.getParameter("studentId")));
        s.setName(request.getParameter("name"));
        s.setSurname(request.getParameter("surname"));
        s.setBirthCertNo(request.getParameter("birthCertNo"));
        s.setGender(request.getParameter("gender"));
        s.setDob(Date.valueOf(request.getParameter("dob")));
        s.setAddress(request.getParameter("address"));
        s.setGuardianName(request.getParameter("guardianName"));
        s.setGuardianContact(request.getParameter("guardianContact"));
        s.setGuardianEmail(request.getParameter("guardianEmail"));
        s.setClassId(Integer.parseInt(request.getParameter("classId")));
        s.setStatus(request.getParameter("status"));

        studentDAO.updateStudent(s);
        response.sendRedirect("StudentController");
    }
}
