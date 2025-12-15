package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.*;
import com.example.primaryschooladmin.model.dao.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ReportsController")
public class ReportsController extends HttpServlet {

    private final ReportsDAO reportsDAO = new ReportsDAO();
    private final ClassDAO classDAO = new ClassDAO();
    private final SubjectDAO subjectDAO = new SubjectDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "dashboard";

        try {
            switch (action) {
                case "filter" -> filterAnalytics(request, response);
                default -> showDashboard(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private Integer parseIntOrNull(String v) {
        try {
            if (v == null || v.isBlank()) return null;
            return Integer.parseInt(v);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    // ---------- Initial page load ----------
    private void showDashboard(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        SummaryCounts counts = reportsDAO.getSummaryCounts();

        // no filters on initial load
        Double overallAverage = reportsDAO.getOverallAverageMark(null, null, null);
        List<LetterStatistic> letterStats = reportsDAO.getLetterDistribution(null, null, null);
        List<ClassPerformance> classAverages = reportsDAO.getClassAverages(null, null, null);
        List<SubjectPerformance> subjectAverages = reportsDAO.getSubjectAverages(null, null, null);
        List<StudentAverage> topStudents = reportsDAO.getTopStudents(5, null, null, null);
        List<StudentAverage> atRiskStudents = reportsDAO.getAtRiskStudents(50, null, null, null);
        List<TermAverage> termAverages = reportsDAO.getTermAverages(null, null, null);

        // for filter dropdowns
        List<SchoolClass> classList = classDAO.getAllClasses();
        List<Subject> subjectList = subjectDAO.getAllSubjects();

        request.setAttribute("counts", counts);
        request.setAttribute("overallAverage", overallAverage);
        request.setAttribute("letterStats", letterStats);
        request.setAttribute("classAverages", classAverages);
        request.setAttribute("subjectAverages", subjectAverages);
        request.setAttribute("topStudents", topStudents);
        request.setAttribute("atRiskStudents", atRiskStudents);
        request.setAttribute("termAverages", termAverages);

        request.setAttribute("classList", classList);
        request.setAttribute("subjectList", subjectList);

        request.getRequestDispatcher("reports.jsp").forward(request, response);
    }

    // ---------- AJAX filter endpoint ----------
    private void filterAnalytics(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        String term = request.getParameter("term");       // "Term 1" / "Term 2" / "" / null
        Integer classId = parseIntOrNull(request.getParameter("classId"));
        Integer subjectId = parseIntOrNull(request.getParameter("subjectId"));

        Double overallAverage = reportsDAO.getOverallAverageMark(term, classId, subjectId);
        List<LetterStatistic> letterStats = reportsDAO.getLetterDistribution(term, classId, subjectId);
        List<ClassPerformance> classAverages = reportsDAO.getClassAverages(term, classId, subjectId);
        List<SubjectPerformance> subjectAverages = reportsDAO.getSubjectAverages(term, classId, subjectId);
        List<StudentAverage> topStudents = reportsDAO.getTopStudents(5, term, classId, subjectId);
        List<StudentAverage> atRiskStudents = reportsDAO.getAtRiskStudents(50, term, classId, subjectId);
        List<TermAverage> termAverages = reportsDAO.getTermAverages(term, classId, subjectId);

        String json = reportsDAO.buildJson(
                overallAverage,
                letterStats,
                classAverages,
                subjectAverages,
                topStudents,
                atRiskStudents,
                termAverages
        );

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }
}
