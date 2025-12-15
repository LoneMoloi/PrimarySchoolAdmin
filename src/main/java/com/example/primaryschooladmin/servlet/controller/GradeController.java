package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.*;
import com.example.primaryschooladmin.model.dao.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/GradeController")
public class GradeController extends HttpServlet {

    private final GradeDAO gradeDAO = new GradeDAO();
    private final StudentDAO studentDAO = new StudentDAO();
    private final SubjectDAO subjectDAO = new SubjectDAO();
    private final TeacherDAO teacherDAO = new TeacherDAO();
    private final ClassDAO classDAO = new ClassDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new" -> showGradeForm(request, response, null);
                case "edit" -> editGrade(request, response);
                case "delete" -> deleteGrade(request, response);
                default -> listGrades(request, response);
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
                insertGrade(request, response);
            } else if ("update".equals(action)) {
                updateGrade(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void listGrades(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        List<Grade> gradeList = gradeDAO.getAllGrades();
        request.setAttribute("gradeList", gradeList);
        request.getRequestDispatcher("grades.jsp").forward(request, response);
    }

    private void showGradeForm(HttpServletRequest request, HttpServletResponse response, Grade existing)
            throws SQLException, ServletException, IOException {

        List<Student> studentList = studentDAO.getAllStudents();
        List<Subject> subjectList = subjectDAO.getAllSubjects();
        List<Teacher> teacherList = teacherDAO.getAllTeachers();
        List<SchoolClass> classList = classDAO.getAllClasses();

        request.setAttribute("students", studentList);
        request.setAttribute("subjects", subjectList);
        request.setAttribute("teachers", teacherList);
        request.setAttribute("classes", classList);

        if (existing != null) {
            request.setAttribute("gradeItem", existing);
        }

        request.getRequestDispatcher("grade-form.jsp").forward(request, response);
    }

    private void insertGrade(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        Grade g = new Grade();
        g.setStudentId(Integer.parseInt(request.getParameter("studentId")));
        g.setSubjectId(Integer.parseInt(request.getParameter("subjectId")));
        g.setTeacherId(Integer.parseInt(request.getParameter("teacherId")));
        g.setClassId(Integer.parseInt(request.getParameter("classId")));
        double mark = Double.parseDouble(request.getParameter("mark"));
        g.setMark(mark); // auto compute letterGrade
        g.setTerm(request.getParameter("term"));
        g.setAssessmentType(request.getParameter("assessmentType"));
        // letterGrade already set by setMark()

        gradeDAO.insertGrade(g);
        response.sendRedirect("GradeController");
    }

    private void deleteGrade(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        gradeDAO.deleteGrade(id);
        response.sendRedirect("GradeController");
    }

    private void editGrade(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        Grade g = gradeDAO.getGradeById(id);
        showGradeForm(request, response, g);
    }

    private void updateGrade(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        Grade g = new Grade();
        g.setGradeId(Integer.parseInt(request.getParameter("gradeId")));
        g.setStudentId(Integer.parseInt(request.getParameter("studentId")));
        g.setSubjectId(Integer.parseInt(request.getParameter("subjectId")));
        g.setTeacherId(Integer.parseInt(request.getParameter("teacherId")));
        g.setClassId(Integer.parseInt(request.getParameter("classId")));
        double mark = Double.parseDouble(request.getParameter("mark"));
        g.setMark(mark); // auto compute letterGrade
        g.setTerm(request.getParameter("term"));
        g.setAssessmentType(request.getParameter("assessmentType"));

        gradeDAO.updateGrade(g);
        response.sendRedirect("GradeController");
    }
}
