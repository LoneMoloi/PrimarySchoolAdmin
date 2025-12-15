package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.dao.TeacherDAO;
import com.example.primaryschooladmin.model.beans.Teacher;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/TeacherController")
public class TeacherController extends HttpServlet {

    private TeacherDAO dao = new TeacherDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "edit" -> showEditForm(request, response);
                case "delete" -> deleteTeacher(request, response);
                default -> listTeachers(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            switch (action) {

                // ================================
                // INSERT NEW TEACHER (WITH LOGIN)
                // ================================
                case "insert" -> {
                    Teacher t = new Teacher();
                    t.setName(request.getParameter("name"));
                    t.setSurname(request.getParameter("surname"));
                    t.setGender(request.getParameter("gender"));
                    t.setDob(Date.valueOf(request.getParameter("dob")));
                    t.setContactNo(request.getParameter("contactNo"));
                    t.setAddress(request.getParameter("address"));
                    t.setQualifications(request.getParameter("qualifications"));
                    t.setJoinDate(Date.valueOf(request.getParameter("joinDate")));

                    // Login fields (from form)
                    String username = request.getParameter("username");
                    String password = request.getParameter("password");
                    String email = request.getParameter("email");

                    dao.insertTeacherWithUser(t, username, password, email);

                    response.sendRedirect("TeacherController");
                }

                // ================================
                // UPDATE TEACHER
                // ================================
                case "update" -> {
                    Teacher t = new Teacher();
                    t.setTeacherId(Integer.parseInt(request.getParameter("teacherId")));
                    t.setName(request.getParameter("name"));
                    t.setSurname(request.getParameter("surname"));
                    t.setGender(request.getParameter("gender"));
                    t.setDob(Date.valueOf(request.getParameter("dob")));
                    t.setContactNo(request.getParameter("contactNo"));
                    t.setAddress(request.getParameter("address"));
                    t.setQualifications(request.getParameter("qualifications"));
                    t.setJoinDate(Date.valueOf(request.getParameter("joinDate")));

                    dao.updateTeacher(t);

                    response.sendRedirect("TeacherController");
                }

                default -> listTeachers(request, response);
            }

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }


    // -------------------------------
    // LIST TEACHERS
    // -------------------------------
    private void listTeachers(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        List<Teacher> teachers = dao.getAllTeachers();
        request.setAttribute("teacherList", teachers);
        request.getRequestDispatcher("teachers.jsp").forward(request, response);
    }


    // -------------------------------
    // EDIT FORM
    // -------------------------------
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Teacher teacher = dao.getTeacherById(id);

        request.setAttribute("teacherItem", teacher);
        request.getRequestDispatcher("edit-teacher.jsp").forward(request, response);
    }


    // -------------------------------

    // DELETE TEACHER
    // -------------------------------
    private void deleteTeacher(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        dao.deleteTeacher(id);

        response.sendRedirect("TeacherController");
    }
}
