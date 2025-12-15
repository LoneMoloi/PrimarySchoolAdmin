package com.example.primaryschooladmin.servlet.controller;

import com.example.primaryschooladmin.model.beans.SchoolClass;
import com.example.primaryschooladmin.model.dao.ClassDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/ClassController")
public class ClassController extends HttpServlet {
    private final ClassDAO classDAO = new ClassDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "edit" -> editClass(request, response);
                case "delete" -> deleteClass(request, response);
                default -> listClasses(request, response);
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
            if ("insert".equals(action)) insertClass(request, response);
            else if ("update".equals(action)) updateClass(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void listClasses(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<SchoolClass> classList = classDAO.getAllClasses();
        request.setAttribute("classList", classList);
        request.getRequestDispatcher("classes.jsp").forward(request, response);
    }

    private void insertClass(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String name = request.getParameter("class_name");
        int year = Integer.parseInt(request.getParameter("year"));

        SchoolClass c = new SchoolClass(name, year);
        classDAO.insertClass(c);
        response.sendRedirect("ClassController");
    }

    private void deleteClass(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        classDAO.deleteClass(id);
        response.sendRedirect("ClassController");
    }

    private void editClass(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        SchoolClass c = classDAO.getClassById(id);
        request.setAttribute("classItem", c);
        request.getRequestDispatcher("edit-class.jsp").forward(request, response);
    }

    private void updateClass(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("class_id"));
        String name = request.getParameter("class_name");
        int year = Integer.parseInt(request.getParameter("year"));

        SchoolClass c = new SchoolClass(id, name, year);
        classDAO.updateClass(c);
        response.sendRedirect("ClassController");
    }
}
