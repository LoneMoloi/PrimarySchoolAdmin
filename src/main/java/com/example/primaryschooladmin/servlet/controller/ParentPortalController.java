package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.Grade;
import com.example.primaryschooladmin.model.beans.Student;
import com.example.primaryschooladmin.model.beans.User;
import com.example.primaryschooladmin.model.dao.GradeDAO;
import com.example.primaryschooladmin.model.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ParentPortal")
public class ParentPortalController extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();
    private final GradeDAO gradeDAO = new GradeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        // Only parents should access this
        if (!"PARENT".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect("dashboard.jsp");
            return;
        }

        try {
            // 1️⃣ All children linked to this parent (via parent_student)
            List<Student> children =
                    studentDAO.getStudentsByParentUserId(user.getUserId());
            request.setAttribute("children", children);

            // 2️⃣ Work out selected child
            Integer selectedChildId = null;
            String childParam = request.getParameter("childId");

            if (childParam != null && !childParam.isBlank()) {
                selectedChildId = Integer.parseInt(childParam);
            } else if (!children.isEmpty()) {
                selectedChildId = children.get(0).getStudentId(); // default: first child
            }

            if (selectedChildId != null) {
                // 3️⃣ Child details + grades
                Student selectedChild = studentDAO.getStudentById(selectedChildId);
                List<Grade> childGrades = gradeDAO.getGradesForStudent(selectedChildId);

                request.setAttribute("selectedChildId", selectedChildId);
                request.setAttribute("selectedChild", selectedChild);
                request.setAttribute("childGrades", childGrades);
            }

            request.getRequestDispatcher("parent-portal.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
