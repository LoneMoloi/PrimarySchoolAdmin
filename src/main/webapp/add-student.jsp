<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page import="com.example.primaryschooladmin.model.beans.User" %>
<%@ include file="header.jsp" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<div class="lo-form-card">
    <h2 class="lo-form-title">Add New Student 👩‍🎓</h2>
    <p style="font-size:12px; color:var(--lo-text-muted); text-align:center; margin-bottom:16px;">
        Register a new learner at Little Oaks Primary School. Fields marked with <span style="color:#dc3545;">*</span> are required.
    </p>

    <form action="StudentController" method="post">
        <input type="hidden" name="action" value="insert">

        <!-- Name & Surname -->
        <div class="lo-form-group">
            <label>First Name <span style="color:#dc3545;">*</span></label>
            <input type="text" name="name" class="lo-input" placeholder="e.g. Neo" required>
        </div>

        <div class="lo-form-group">
            <label>Surname <span style="color:#dc3545;">*</span></label>
            <input type="text" name="surname" class="lo-input" placeholder="e.g. Dintwe" required>
        </div>

        <!-- Birth cert + Gender -->
        <div class="lo-form-group">
            <label>Birth Certificate Number <span style="color:#dc3545;">*</span></label>
            <input type="text" name="birthCertNo" class="lo-input" placeholder="e.g. 123456789" maxlength="9" required>
        </div>

        <div class="lo-form-group">
            <label>Gender <span style="color:#dc3545;">*</span></label>
            <select name="gender" class="lo-select" required>
                <option value="" disabled selected>Select gender</option>
                <option value="Male">Male</option>
                <option value="Female">Female</option>
                <option value="Other">Other</option>
            </select>
        </div>

        <!-- DOB & Address -->
        <div class="lo-form-group">
            <label>Date of Birth <span style="color:#dc3545;">*</span></label>
            <input type="date" name="dob" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Address <span style="color:#dc3545;">*</span></label>
            <input type="text" name="address" class="lo-input" placeholder="e.g. Gaborone, Block 8" required>
        </div>

        <!-- Guardian details -->
        <div class="lo-form-group">
            <label>Guardian Name <span style="color:#dc3545;">*</span></label>
            <input type="text" name="guardianName" class="lo-input" placeholder="e.g. Kgomotso Dintwe" required>
        </div>

        <div class="lo-form-group">
            <label>Guardian Contact <span style="color:#dc3545;">*</span></label>
            <input type="text" name="guardianContact" class="lo-input" placeholder="e.g. 71234567" required>
        </div>

        <div class="lo-form-group">
            <label>Guardian Email</label>
            <input type="email" name="guardianEmail" class="lo-input" placeholder="e.g. guardian@mail.com">
        </div>

        <!-- Class & Status -->
        <div class="lo-form-group">
            <label>Class <span style="color:#dc3545;">*</span></label>
            <!-- For now, simple select with class IDs 1–3 as in your sample data -->
            <!-- Later you can replace this with a dynamic list from classrooms table -->
            <select name="classId" class="lo-select" required>
                <option value="" disabled selected>Select class</option>
                <option value="1">Standard 1</option>
                <option value="2">Standard 2</option>
                <option value="3">Standard 3</option>
            </select>
        </div>

        <div class="lo-form-group">
            <label>Status</label>
            <select name="status" class="lo-select">
                <option value="Active" selected>Active</option>
                <option value="Inactive">Inactive</option>
                <option value="Transferred">Transferred</option>
                <option value="Graduated">Graduated</option>
            </select>
        </div>

        <!-- Buttons -->
        <button type="submit" class="lo-btn lo-btn-primary" style="width:100%; margin-top:12px;">
            Save Student
        </button>

        <button type="button" class="lo-btn lo-btn-outline" style="width:100%; margin-top:8px;"
                onclick="location.href='StudentController'">
            Cancel &amp; Back to List
        </button>

        <p style="color:red; margin-top:10px; font-size:13px;">${msg}</p>
    </form>
</div>

<%@ include file="footer.jsp" %>
