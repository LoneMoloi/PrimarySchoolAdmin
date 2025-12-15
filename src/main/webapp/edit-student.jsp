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
    <h2 class="lo-form-title">Edit Student ✏️</h2>
    <p style="font-size:12px; color:var(--lo-text-muted); text-align:center; margin-bottom:16px;">
        Update learner details for Little Oaks Primary School.
    </p>

    <form action="StudentController" method="post">

        <!-- Required for update -->
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="studentId" value="${studentItem.studentId}">

        <!-- Name & Surname -->
        <div class="lo-form-group">
            <label>First Name <span style="color:#dc3545;">*</span></label>
            <input type="text" name="name" class="lo-input" value="${studentItem.name}" required>
        </div>

        <div class="lo-form-group">
            <label>Surname <span style="color:#dc3545;">*</span></label>
            <input type="text" name="surname" class="lo-input" value="${studentItem.surname}" required>
        </div>

        <!-- Birth Cert & Gender -->
        <div class="lo-form-group">
            <label>Birth Certificate Number <span style="color:#dc3545;">*</span></label>
            <input type="text" name="birthCertNo" maxlength="9" class="lo-input"
                   value="${studentItem.birthCertNo}" required>
        </div>

        <div class="lo-form-group">
            <label>Gender <span style="color:#dc3545;">*</span></label>
            <select name="gender" class="lo-select" required>
                <option value="Male"   ${studentItem.gender == 'Male' ? 'selected' : ''}>Male</option>
                <option value="Female" ${studentItem.gender == 'Female' ? 'selected' : ''}>Female</option>
                <option value="Other"  ${studentItem.gender == 'Other' ? 'selected' : ''}>Other</option>
            </select>
        </div>

        <!-- DOB & Address -->
        <div class="lo-form-group">
            <label>Date of Birth <span style="color:#dc3545;">*</span></label>
            <input type="date" name="dob" class="lo-input" value="${studentItem.dob}" required>
        </div>

        <div class="lo-form-group">
            <label>Address <span style="color:#dc3545;">*</span></label>
            <input type="text" name="address" class="lo-input" value="${studentItem.address}" required>
        </div>

        <!-- Guardian information -->
        <div class="lo-form-group">
            <label>Guardian Name <span style="color:#dc3545;">*</span></label>
            <input type="text" name="guardianName" class="lo-input" value="${studentItem.guardianName}" required>
        </div>

        <div class="lo-form-group">
            <label>Guardian Contact <span style="color:#dc3545;">*</span></label>
            <input type="text" name="guardianContact" class="lo-input" value="${studentItem.guardianContact}" required>
        </div>

        <div class="lo-form-group">
            <label>Guardian Email</label>
            <input type="email" name="guardianEmail" class="lo-input" value="${studentItem.guardianEmail}">
        </div>

        <!-- Class -->
        <div class="lo-form-group">
            <label>Class <span style="color:#dc3545;">*</span></label>
            <select name="classId" class="lo-select" required>
                <option value="1" ${studentItem.classId == 1 ? 'selected' : ''}>Standard 1</option>
                <option value="2" ${studentItem.classId == 2 ? 'selected' : ''}>Standard 2</option>
                <option value="3" ${studentItem.classId == 3 ? 'selected' : ''}>Standard 3</option>
            </select>
        </div>

        <!-- Status -->
        <div class="lo-form-group">
            <label>Status</label>
            <select name="status" class="lo-select">
                <option value="Active"      ${studentItem.status == 'Active' ? 'selected' : ''}>Active</option>
                <option value="Inactive"    ${studentItem.status == 'Inactive' ? 'selected' : ''}>Inactive</option>
                <option value="Transferred" ${studentItem.status == 'Transferred' ? 'selected' : ''}>Transferred</option>
                <option value="Graduated"   ${studentItem.status == 'Graduated' ? 'selected' : ''}>Graduated</option>
            </select>
        </div>

        <!-- Save & cancel buttons -->
        <button type="submit" class="lo-btn lo-btn-primary" style="width:100%; margin-top:12px;">
            Update Student
        </button>

        <button type="button" class="lo-btn lo-btn-outline" style="width:100%; margin-top:8px;"
                onclick="location.href='StudentController'">
            Cancel &amp; Back to List
        </button>

        <p style="color:red; margin-top:10px; font-size:13px;">${msg}</p>
    </form>
</div>

<%@ include file="footer.jsp" %>
