<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="lo-form-card">
    <h2 class="lo-form-title">Edit Teacher ✏️</h2>
    <p style="font-size:12px; color:var(--lo-text-muted); text-align:center; margin-bottom:16px;">
        Update teacher information.
    </p>

    <form action="TeacherController" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="teacherId" value="${teacherItem.teacherId}">

        <div class="lo-form-group">
            <label>First Name *</label>
            <input type="text" name="name" class="lo-input" value="${teacherItem.name}" required>
        </div>

        <div class="lo-form-group">
            <label>Surname *</label>
            <input type="text" name="surname" class="lo-input" value="${teacherItem.surname}" required>
        </div>

        <div class="lo-form-group">
            <label>Gender *</label>
            <select name="gender" class="lo-select" required>
                <option value="Male"   ${teacherItem.gender == 'Male' ? 'selected' : ''}>Male</option>
                <option value="Female" ${teacherItem.gender == 'Female' ? 'selected' : ''}>Female</option>
                <option value="Other"  ${teacherItem.gender == 'Other' ? 'selected' : ''}>Other</option>
            </select>
        </div>

        <div class="lo-form-group">
            <label>Date of Birth *</label>
            <input type="date" name="dob" class="lo-input" value="${teacherItem.dob}" required>
        </div>

        <div class="lo-form-group">
            <label>Contact Number *</label>
            <input type="text" name="contactNo" class="lo-input" value="${teacherItem.contactNo}" required>
        </div>

        <div class="lo-form-group">
            <label>Address *</label>
            <input type="text" name="address" class="lo-input" value="${teacherItem.address}" required>
        </div>

        <div class="lo-form-group">
            <label>Qualifications *</label>
            <textarea name="qualifications" class="lo-input" rows="2" required>${teacherItem.qualifications}</textarea>
        </div>

        <div class="lo-form-group">
            <label>Join Date *</label>
            <input type="date" name="joinDate" class="lo-input" value="${teacherItem.joinDate}" required>
        </div>

        <button class="lo-btn lo-btn-primary" style="width:100%; margin-top:12px;">Update Teacher</button>
        <button type="button" class="lo-btn lo-btn-outline" style="width:100%; margin-top:8px;"
                onclick="location.href='TeacherController'">Cancel</button>
    </form>
</div>

<%@ include file="footer.jsp" %>
