package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.Subject;
import com.example.primaryschooladmin.model.beans.Teacher;
import com.example.primaryschooladmin.model.dao.SubjectDAO;
import com.example.primaryschooladmin.model.dao.TeacherDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/SubjectController")
public class SubjectController extends HttpServlet {

    private final SubjectDAO subjectDAO = new SubjectDAO();
    private final TeacherDAO teacherDAO = new TeacherDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new" -> showSubjectForm(request, response, null);
                case "edit" -> editSubject(request, response);
                case "delete" -> deleteSubject(request, response);
                default -> listSubjects(request, response);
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
            if ("insert".equals(action)) {
                insertSubject(request, response);
            } else if ("update".equals(action)) {
                updateSubject(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    // ✅ Show list
    private void listSubjects(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        List<Subject> subjectList = subjectDAO.getAllSubjects();
        request.setAttribute("subjectList", subjectList);
        request.getRequestDispatcher("subjects.jsp").forward(request, response);
    }

    // ✅ Show form for new or edit
    private void showSubjectForm(HttpServletRequest request, HttpServletResponse response, Subject existing)
            throws SQLException, ServletException, IOException {

        List<Teacher> teacherList = teacherDAO.getAllTeachers();
        request.setAttribute("teachers", teacherList);

        if (existing != null) {
            request.setAttribute("subject", existing);
        }

        request.getRequestDispatcher("subject-form.jsp").forward(request, response);
    }

    // ✅ Insert
    private void insertSubject(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        String subjectName = request.getParameter("subjectName");
        int teacherId = Integer.parseInt(request.getParameter("teacherId"));

        // Duplicate check (same subject + same teacher)
        if (subjectDAO.isDuplicateAssignment(subjectName, teacherId)) {
            List<Teacher> teacherList = teacherDAO.getAllTeachers();
            request.setAttribute("teachers", teacherList);
            request.setAttribute("errorMessage", "This teacher is already assigned to that subject.");
            request.setAttribute("subjectName", subjectName);
            request.getRequestDispatcher("subject-form.jsp").forward(request, response);
            return;
        }

        Subject s = new Subject();
        s.setSubjectName(subjectName);
        s.setTeacherId(teacherId);

        subjectDAO.insertSubject(s);
        response.sendRedirect("SubjectController");
    }

    // ✅ Delete
    private void deleteSubject(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        subjectDAO.deleteSubject(id);
        response.sendRedirect("SubjectController");
    }

    // ✅ Edit (load form with data)
    private void editSubject(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Subject s = subjectDAO.getSubjectById(id);
        showSubjectForm(request, response, s);
    }

    // ✅ Update
    private void updateSubject(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("subjectId"));
        String subjectName = request.getParameter("subjectName");
        int teacherId = Integer.parseInt(request.getParameter("teacherId"));

        // Duplicate check on update as well
        if (subjectDAO.isDuplicateAssignment(subjectName, teacherId)) {
            List<Teacher> teacherList = teacherDAO.getAllTeachers();
            Subject s = new Subject(id, subjectName, teacherId, null);

            request.setAttribute("teachers", teacherList);
            request.setAttribute("subject", s);
            request.setAttribute("errorMessage", "This teacher is already assigned to that subject.");
            request.getRequestDispatcher("subject-form.jsp").forward(request, response);
            return;
        }

        Subject s = new Subject();
        s.setSubjectId(id);
        s.setSubjectName(subjectName);
        s.setTeacherId(teacherId);

        subjectDAO.updateSubject(s);
        response.sendRedirect("SubjectController");
    }
}
