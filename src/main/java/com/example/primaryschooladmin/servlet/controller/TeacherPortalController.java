package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.*;
import com.example.primaryschooladmin.model.dao.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/TeacherPortal")
public class TeacherPortalController extends HttpServlet {

    private final TeacherDAO teacherDAO = new TeacherDAO();
    private final SubjectDAO subjectDAO = new SubjectDAO();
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
        if (!"TEACHER".equalsIgnoreCase(user.getRole())) {
            response.sendRedirect("dashboard.jsp");
            return;
        }

        try {
            // 1. Find teacher row linked to this user
            Teacher teacher = teacherDAO.findByUserId(user.getUserId());
            if (teacher == null) {
                request.setAttribute("msg",
                        "No teacher profile is linked to this account. Please ask the administrator to complete your setup.");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                return;
            }

            int teacherId = teacher.getTeacherId();

            // 2. Handle request for viewing individual student grades (check first)
            String action = request.getParameter("action");
            if ("viewGrades".equals(action)) {
                String studentIdParam = request.getParameter("studentId");
                String subjectIdParam = request.getParameter("subjectId");
                if (studentIdParam != null && subjectIdParam != null) {
                    int studentId = Integer.parseInt(studentIdParam);
                    int viewSubjectId = Integer.parseInt(subjectIdParam);
                    
                    // Get the subject details
                    Subject viewSubject = subjectDAO.getSubjectById(viewSubjectId);
                    List<Grade> studentGrades = gradeDAO.getStudentGradesInSubject(studentId, viewSubjectId);
                    
                    request.setAttribute("studentGrades", studentGrades);
                    request.setAttribute("studentId", studentId);
                    request.setAttribute("selectedSubject", viewSubject);
                    request.getRequestDispatcher("view-student-grades.jsp").forward(request, response);
                    return;
                }
            }

            // 3. Load subjects taught by this teacher (using subjects.teacher_id)
            List<Subject> mySubjects = subjectDAO.getSubjectsByTeacher(teacherId);
            request.setAttribute("subjectsForTeacher", mySubjects);
            request.setAttribute("teacher", teacher);

            // 4. Determine which subject is selected (from sidebar link)
            Integer selectedSubjectId = null;
            Subject selectedSubject = null;

            String subjectParam = request.getParameter("subjectId");
            if (subjectParam != null && !subjectParam.isBlank()) {
                selectedSubjectId = Integer.parseInt(subjectParam);
            } else if (!mySubjects.isEmpty()) {
                selectedSubjectId = mySubjects.get(0).getSubjectId();
            }

            request.setAttribute("selectedSubjectId", selectedSubjectId);

            if (selectedSubjectId != null) {
                for (Subject s : mySubjects) {
                    if (s.getSubjectId() == selectedSubjectId) {
                        selectedSubject = s;
                        break;
                    }
                }

                if (selectedSubject != null) {
                    // 5. Load students that this teacher teaches for the selected subject
                    List<TeacherStudentView> studentsForSubject =
                            studentDAO.getStudentsForTeacherAndSubject(teacherId, selectedSubjectId);
                    request.setAttribute("studentsForSubject", studentsForSubject);

                    // 6. Load all grades for this subject
                    List<Grade> gradesForSubject = gradeDAO.getGradesByTeacherAndSubject(teacherId, selectedSubjectId);
                    request.setAttribute("gradesForSubject", gradesForSubject);

                    // 7. Load subject performance statistics
                    SubjectPerformance subjectPerformance = gradeDAO.getSubjectPerformance(teacherId, selectedSubjectId);
                    request.setAttribute("subjectPerformance", subjectPerformance);

                    // 8. Load top performing student in this subject
                    StudentAverage topStudent = gradeDAO.getTopStudentInSubject(teacherId, selectedSubjectId);
                    request.setAttribute("topStudent", topStudent);
                }
            }

            request.setAttribute("selectedSubject", selectedSubject);

            // 9. Forward to the Teacher Portal JSP
            request.getRequestDispatcher("teacher-portal.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
