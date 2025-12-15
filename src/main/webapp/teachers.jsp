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

<div class="lo-card">

    <!-- Header / Hero -->
    <div class="lo-dashboard-hero">
        <div class="lo-dashboard-hero-main">
            <div class="lo-dashboard-hero-badge">
                👩‍🏫 Manage Teachers
            </div>
            <h1 class="lo-dashboard-hero-title">Teacher Records</h1>
            <p class="lo-dashboard-hero-subtitle">
                Register, update or remove teachers who form the academic backbone of Little Oaks.
            </p>
        </div>

        <div style="text-align:right; font-size:12px; color:var(--lo-text-muted);">
            <div>Dashboard / <strong>Teachers</strong></div>
            <div>Role: <strong><%= user.getRole() %></strong></div>
        </div>
    </div>

    <!-- Actions Row -->
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:15px; flex-wrap:wrap;">
        <button class="lo-btn lo-btn-primary" onclick="location.href='add-teacher.jsp'">
            ➕ Add Teacher
        </button>

        <div style="display:flex; align-items:center; gap:8px;">
            <label style="font-size:12px; color:var(--lo-text-muted);">Search:</label>
            <input type="text" id="teacherSearch" class="lo-input" placeholder="Search by name, qualification or gender..."
                   style="max-width:260px;">
        </div>
    </div>

    <!-- Teacher Table -->
    <table class="lo-table" id="teachersTable">
        <thead>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Gender</th>
            <th>DOB</th>
            <th>Contact</th>
            <th>Qualifications</th>
            <th>Join Date</th>
            <th style="width:130px;">Actions</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="t" items="${teacherList}">
            <tr>
                <td>${t.teacherId}</td>
                <td>${t.name} ${t.surname}</td>
                <td>${t.gender}</td>
                <td>${t.dob}</td>
                <td>${t.contactNo}</td>
                <td>${t.qualifications}</td>
                <td>${t.joinDate}</td>

                <td>
                    <button class="lo-btn lo-btn-outline"
                            style="font-size:11px; padding:4px 10px;"
                            onclick="location.href='TeacherController?action=edit&id=${t.teacherId}'">
                        ✏️ Edit
                    </button>

                    <button class="lo-btn lo-btn-primary"
                            style="font-size:11px; padding:4px 10px; background:#dc3545;"
                            onclick="if(confirm('Delete this teacher?')) location.href='TeacherController?action=delete&id=${t.teacherId}'">
                        🗑 Delete
                    </button>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty teacherList}">
        <p style="margin-top:12px; font-size:13px; color:var(--lo-text-muted);">
            No teachers found. Click <strong>Add Teacher</strong> to create your first entry.
        </p>
    </c:if>
</div>

<script>
    const searchInput = document.getElementById('teacherSearch');
    const table = document.getElementById('teachersTable');
    const rows = table ? table.getElementsByTagName('tr') : [];

    searchInput.addEventListener('input', function () {
        const filter = this.value.toLowerCase();

        for (let i = 1; i < rows.length; i++) {
            const row = rows[i];
            const text = row.textContent.toLowerCase();
            row.style.display = text.includes(filter) ? '' : 'none';
        }
    });
</script>

<%@ include file="footer.jsp" %>
