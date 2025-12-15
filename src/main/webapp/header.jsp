<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.primaryschooladmin.model.beans.User" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Little Oaks School Portal</title>
    <link rel="stylesheet" href="css/main.css">
</head>
<body>
    <%
    User headerUser = (User) session.getAttribute("user");
%>

<div class="lo-navbar">
    <div class="lo-brand" onclick="location.href='dashboard.jsp'" style="cursor:pointer;">
        <div class="lo-brand-logo">🌳</div>
        <div class="lo-brand-text">
            <span>Little Oaks Portal</span>
            <span>Small learners, strong roots.</span>
        </div>
    </div>

    <ul class="lo-nav-links">
        <%
            if (headerUser != null) {
                String role = headerUser.getRole();
                if ("ADMIN".equalsIgnoreCase(role)) {
        %>
        <li><a href="dashboard.jsp">Admin Dashboard</a></li>
        <li><a href="StudentController">Students</a></li>
        <li><a href="TeacherController">Teachers</a></li>
        <li><a href="ClassController">Classes</a></li>
        <li><a href="SubjectController">Subjects</a></li>
        <li><a href="GradeController">Grades</a></li>
        <%
        } else if ("TEACHER".equalsIgnoreCase(role)) {
        %>
        <li><a href="dashboard.jsp">Teacher Home</a></li>
        <c:if test="${user.role == 'TEACHER'}">
            <li><a href="TeacherStudents">My Students</a></li>
            <li><a href="TeacherGradebook">My Gradebook</a></li>
        </c:if>


        <%
        } else if ("PARENT".equalsIgnoreCase(role)) {
        %>
        <li><a href="dashboard.jsp">Parent Home</a></li>
        <li><a href="ParentController">My Child</a></li>
        <%
                }
            }
        %>
    </ul>

    <div class="lo-nav-cta">
        <%
            if (headerUser != null) {
        %>
        <button class="lo-btn lo-btn-outline" disabled>
            👤 <%= headerUser.getUsername() %> (<%= headerUser.getRole() %>)
        </button>
        <button class="lo-btn lo-btn-primary" onclick="location.href='auth?action=logout'">
            Logout
        </button>
        <%
        } else {
        %>
        <button class="lo-btn lo-btn-outline" onclick="location.href='login.jsp'">Login</button>
        <button class="lo-btn lo-btn-primary" onclick="location.href='register.jsp'">Register</button>
        <%
            }
        %>
    </div>
</div>

<div class="lo-page-wrapper">
    <div class="lo-content">
