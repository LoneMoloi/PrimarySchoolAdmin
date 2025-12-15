package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.User;
import com.example.primaryschooladmin.model.beans.Teacher;
import com.example.primaryschooladmin.model.beans.Subject;
import com.example.primaryschooladmin.model.beans.TeacherStudentView;
import com.example.primaryschooladmin.model.dao.TeacherDAO;
import com.example.primaryschooladmin.model.dao.SubjectDAO;
import com.example.primaryschooladmin.model.dao.StudentDAO;
import com.example.primaryschooladmin.model.dao.GradeDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/TeacherGradebook")
public class TeacherGradebookController extends HttpServlet {

    private final TeacherDAO teacherDAO = new TeacherDAO();
    private final SubjectDAO subjectDAO = new SubjectDAO();
    private final StudentDAO studentDAO = new StudentDAO();
    private final GradeDAO gradeDAO = new GradeDAO();   // we'll use this in Step 3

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
            // not a teacher → bounce back to dashboard
            response.sendRedirect("dashboard.jsp");
            return;
        }

        try {
            // 1️⃣ Get Teacher profile for this logged-in user
            Teacher teacher = teacherDAO.findByUserId(user.getUserId());
            if (teacher == null) {
                request.setAttribute("msg",
                        "No teacher profile is linked to this account. Please contact the administrator.");
                request.getRequestDispatcher("dashboard.jsp").forward(request, response);
                return;
            }

            int teacherId = teacher.getTeacherId();

            // 2️⃣ Load ONLY this teacher's subjects
            List<Subject> mySubjects = subjectDAO.getSubjectsByTeacher(teacherId);
            request.setAttribute("subjectsForTeacher", mySubjects);
            request.setAttribute("teacher", teacher);

            // 3️⃣ Work out selected subject (from dropdown or default first subject)
            Integer selectedSubjectId = null;
            String subjectParam = request.getParameter("subjectId");

            if (subjectParam != null && !subjectParam.isBlank()) {
                selectedSubjectId = Integer.parseInt(subjectParam);
            } else if (!mySubjects.isEmpty()) {
                selectedSubjectId = mySubjects.get(0).getSubjectId();
            }

            request.setAttribute("selectedSubjectId", selectedSubjectId);

            // 4️⃣ If we have a subject selected, load students for that subject
            if (selectedSubjectId != null) {
                // ⬇️ This method will return students the teacher teaches for that subject
                // We'll implement it in StudentDAO in the next step
                List<TeacherStudentView> studentsForSubject =
                        studentDAO.getStudentsForTeacherAndSubject(teacherId, selectedSubjectId);

                request.setAttribute("studentsForSubject", studentsForSubject);
            }

            // 5️⃣ Forward to gradebook JSP (to be created)
            request.getRequestDispatcher("teacher-gradebook.jsp").forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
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

        String action = request.getParameter("action");
        if (action == null) action = "save";

        try {
            switch (action) {
                case "save" -> saveGrades(request, response, user);
                default -> response.sendRedirect("TeacherGradebook");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    /**
     * Handles saving / updating marks for the selected subject.
     * We will wire this to GradeDAO in the next step.
     */
    private void saveGrades(HttpServletRequest request, HttpServletResponse response, User user)
            throws SQLException, IOException, ServletException {

        Teacher teacher = teacherDAO.findByUserId(user.getUserId());
        if (teacher == null) {
            response.sendRedirect("dashboard.jsp");
            return;
        }

        int teacherId = teacher.getTeacherId();
        int classId = 0;

        String subjectIdStr = request.getParameter("subjectId");
        String term = request.getParameter("term");
        String assessmentType = request.getParameter("assessmentType");

        if (subjectIdStr == null || subjectIdStr.isBlank()) {
            request.setAttribute("msg", "Please select a subject.");
            doGet(request, response);
            return;
        }

        int subjectId = Integer.parseInt(subjectIdStr);

        // Get students again
        List<TeacherStudentView> students =
                studentDAO.getStudentsForTeacherAndSubject(teacherId, subjectId);

        for (TeacherStudentView st : students) {
            String markField = request.getParameter("mark_" + st.getStudentId());
            if (markField == null || markField.isBlank()) continue;

            try {
                double mark = Double.parseDouble(markField);

                gradeDAO.saveOrUpdateGrade(
                        st.getStudentId(),
                        subjectId,
                        teacherId,
                        st.getClassId(),
                        term,
                        assessmentType,
                        mark
                );

            } catch (NumberFormatException ignore) {
            }
        }

        // After saving → reload gradebook with SAME subject
        response.sendRedirect("TeacherGradebook?subjectId=" + subjectId);
    }

}
