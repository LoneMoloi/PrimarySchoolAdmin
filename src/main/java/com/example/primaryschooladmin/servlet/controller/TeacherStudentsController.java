package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.Student;
import com.example.primaryschooladmin.model.beans.Subject;
import com.example.primaryschooladmin.model.beans.Teacher;
import com.example.primaryschooladmin.model.beans.User;
import com.example.primaryschooladmin.model.dao.StudentDAO;
import com.example.primaryschooladmin.model.dao.SubjectDAO;
import com.example.primaryschooladmin.model.dao.TeacherDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/TeacherStudents")
public class TeacherStudentsController extends HttpServlet {

    private TeacherDAO teacherDAO = new TeacherDAO();
    private StudentDAO studentDAO = new StudentDAO();
    private SubjectDAO subjectDAO = new SubjectDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // 1️⃣ Get teacher information
            Teacher teacher = teacherDAO.findByUserId(user.getUserId());

            // 2️⃣ Get subjects they teach
            List<Subject> subjectList = subjectDAO.getSubjectsByTeacher(teacher.getTeacherId());
            request.setAttribute("subjects", subjectList);

            // 3️⃣ Optional subject filter
            String subjectIdParam = request.getParameter("subjectId");
            List<Student> students;

            if (subjectIdParam != null && !subjectIdParam.isEmpty()) {
                int subjectId = Integer.parseInt(subjectIdParam);
                students = studentDAO.getStudentsBySubject(subjectId);
            } else {
                students = studentDAO.getStudentsByTeacher(teacher.getTeacherId());
            }

            request.setAttribute("students", students);

            // 4️⃣ Forward to JSP
            request.getRequestDispatcher("teacher_students.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
