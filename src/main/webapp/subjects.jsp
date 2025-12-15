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
    <div class="lo-dashboard-hero">
        <div class="lo-dashboard-hero-main">
            <div class="lo-dashboard-hero-badge">📚 Manage Subjects</div>
            <h1 class="lo-dashboard-hero-title">Subjects</h1>
            <p class="lo-dashboard-hero-subtitle">
                Assign subjects to teachers and manage the curriculum for Little Oaks Primary School.
            </p>
        </div>

        <div style="text-align:right; font-size:12px; color:var(--lo-text-muted);">
            Dashboard / <strong>Subjects</strong><br>
            Role: <strong><%= user.getRole() %></strong>
        </div>
    </div>

    <!-- Actions -->
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:15px; flex-wrap:wrap;">
        <button class="lo-btn lo-btn-primary" onclick="location.href='SubjectController?action=new'">
            ➕ Add Subject
        </button>

        <div style="display:flex; align-items:center; gap:8px;">
            <label style="font-size:12px; color:var(--lo-text-muted);">Search:</label>
            <input id="subjectSearch" class="lo-input" placeholder="Search by subject or teacher..." style="max-width:260px;">
        </div>
    </div>

    <!-- Table -->
    <table class="lo-table" id="subjectsTable">
        <thead>
        <tr>
            <th>ID</th>
            <th>Subject Name</th>
            <th>Teacher</th>
            <th style="width:140px;">Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="s" items="${subjectList}">
            <tr>
                <td>${s.subjectId}</td>
                <td>${s.subjectName}</td>
                <td>${s.teacherName}</td>
                <td>
                    <button class="lo-btn lo-btn-outline"
                            style="font-size:11px; padding:4px 10px;"
                            onclick="location.href='SubjectController?action=edit&id=${s.subjectId}'">
                        ✏️ Edit
                    </button>
                    <button class="lo-btn lo-btn-primary"
                            style="font-size:11px; padding:4px 10px; background:#dc3545;"
                            onclick="if(confirm('Delete this subject?')) location.href='SubjectController?action=delete&id=${s.subjectId}'">
                        🗑 Delete
                    </button>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty subjectList}">
        <p style="margin-top:10px; font-size:13px; color:var(--lo-text-muted);">
            No subjects found. Click <strong>Add Subject</strong> to create one.
        </p>
    </c:if>
</div>

<script>
    const sInput = document.getElementById('subjectSearch');
    const sTable = document.getElementById('subjectsTable');
    const sRows = sTable ? sTable.getElementsByTagName('tr') : [];

    if (sInput && sTable) {
        sInput.addEventListener('input', function () {
            const filter = this.value.toLowerCase();
            for (let i = 1; i < sRows.length; i++) {
                const row = sRows[i];
                const text = row.textContent.toLowerCase();
                row.style.display = text.includes(filter) ? '' : 'none';
            }
        });
    }
</script>

<%@ include file="footer.jsp" %>
