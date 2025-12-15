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
            <div class="lo-dashboard-hero-badge">🧮 Manage Grades</div>
            <h1 class="lo-dashboard-hero-title">Learner Grades</h1>
            <p class="lo-dashboard-hero-subtitle">
                Capture and track marks, terms, and assessments for Little Oaks learners.
            </p>
        </div>

        <div style="text-align:right; font-size:12px; color:var(--lo-text-muted);">
            Dashboard / <strong>Grades</strong><br>
            Role: <strong><%= user.getRole() %></strong>
        </div>
    </div>

    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:15px; flex-wrap:wrap;">
        <button class="lo-btn lo-btn-primary" onclick="location.href='GradeController?action=new'">
            ➕ Add Grade
        </button>

        <div style="display:flex; align-items:center; gap:8px;">
            <label style="font-size:12px; color:var(--lo-text-muted);">Search:</label>
            <input id="gradeSearch" class="lo-input" placeholder="Filter by student, subject or teacher..."
                   style="max-width:260px;">
        </div>
    </div>

    <table class="lo-table" id="gradesTable">
        <thead>
        <tr>
            <th>Student</th>
            <th>Class</th>
            <th>Subject</th>
            <th>Term</th>
            <th>Assessment</th>
            <th>Mark (%)</th>
            <th>Letter</th>
            <th>Teacher</th>
            <th>Recorded</th>
            <th style="width:140px;">Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="g" items="${gradeList}">
            <tr>
                <td>${g.studentName}</td>
                <td>${g.className}</td>
                <td>${g.subjectName}</td>
                <td>${g.term}</td>
                <td>${g.assessmentType}</td>
                <td>${g.mark}</td>
                <td>${g.letterGrade}</td>
                <td>${g.teacherName}</td>
                <td>${g.recordedAt}</td>
                <td>
                    <button class="lo-btn lo-btn-outline"
                            style="font-size:11px; padding:4px 10px;"
                            onclick="location.href='GradeController?action=edit&id=${g.gradeId}'">
                        ✏️ Edit
                    </button>
                    <button class="lo-btn lo-btn-primary"
                            style="font-size:11px; padding:4px 10px; background:#dc3545;"
                            onclick="if(confirm('Delete this grade?')) location.href='GradeController?action=delete&id=${g.gradeId}'">
                        🗑 Delete
                    </button>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty gradeList}">
        <p style="margin-top:12px; font-size:13px; color:var(--lo-text-muted);">
            No grades recorded yet.
        </p>
    </c:if>
</div>

<script>
    const gInput = document.getElementById('gradeSearch');
    const gTable = document.getElementById('gradesTable');
    const gRows = gTable ? gTable.getElementsByTagName('tr') : [];

    if (gInput && gTable) {
        gInput.addEventListener('input', function () {
            const filter = this.value.toLowerCase();
            for (let i = 1; i < gRows.length; i++) {
                const row = gRows[i];
                const text = row.textContent.toLowerCase();
                row.style.display = text.includes(filter) ? '' : 'none';
            }
        });
    }
</script>

<%@ include file="footer.jsp" %>
