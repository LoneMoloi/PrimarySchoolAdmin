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

    <!-- Top header / breadcrumb -->
    <div class="lo-dashboard-hero">
        <div class="lo-dashboard-hero-main">
            <div class="lo-dashboard-hero-badge">
                👩‍🎓 Manage Students
            </div>
            <h1 class="lo-dashboard-hero-title">
                Student Records
            </h1>
            <p class="lo-dashboard-hero-subtitle">
                Register new learners, update their details, assign classes and manage their status at Little Oaks.
            </p>
        </div>
        <div style="text-align:right; font-size:12px; color:var(--lo-text-muted);">
            <div>Dashboard / <strong>Students</strong></div>
            <div>Role: <strong><%= user.getRole() %></strong></div>
        </div>
    </div>

    <!-- Actions row (Add + Search) -->
    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:12px; gap:10px; flex-wrap:wrap;">
        <button class="lo-btn lo-btn-primary" onclick="location.href='add-student.jsp'">
            ➕ Add New Student
        </button>

        <div style="display:flex; align-items:center; gap:8px;">
            <label style="font-size:12px; color:var(--lo-text-muted);">Search:</label>
            <input type="text" id="studentSearch" class="lo-input" placeholder="Search by name, guardian or birth cert..."
                   style="max-width:260px;">
        </div>
    </div>

    <!-- Students table -->
    <table class="lo-table" id="studentsTable">
        <thead>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Gender</th>
            <th>DOB</th>
            <th>Class</th>
            <th>Guardian</th>
            <th>Contact</th>
            <th>Status</th>
            <th style="width:130px;">Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="s" items="${studentList}">
            <tr>
                <td>${s.studentId}</td>
                <td>${s.name} ${s.surname}</td>
                <td>${s.gender}</td>
                <td>${s.dob}</td>
                <td>${s.classId}</td>
                <td>${s.guardianName}</td>
                <td>${s.guardianContact}</td>
                <td>
                    <c:choose>
                        <c:when test="${s.status == 'Active'}">
                            <span style="padding:3px 8px; border-radius:999px; background:#e6f6ea; color:#198754; font-size:11px;">
                                Active
                            </span>
                        </c:when>
                        <c:when test="${s.status == 'Transferred'}">
                            <span style="padding:3px 8px; border-radius:999px; background:#fff3cd; color:#856404; font-size:11px;">
                                Transferred
                            </span>
                        </c:when>
                        <c:when test="${s.status == 'Graduated'}">
                            <span style="padding:3px 8px; border-radius:999px; background:#e0ecff; color:#0d6efd; font-size:11px;">
                                Graduated
                            </span>
                        </c:when>
                        <c:otherwise>
                            <span style="padding:3px 8px; border-radius:999px; background:#f8d7da; color:#842029; font-size:11px;">
                                    ${s.status}
                            </span>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <button class="lo-btn lo-btn-outline"
                            style="font-size:11px; padding:4px 10px;"
                            onclick="location.href='StudentController?action=edit&id=${s.studentId}'">
                        ✏️ Edit
                    </button>
                    <button class="lo-btn lo-btn-primary"
                            style="font-size:11px; padding:4px 10px; background:#dc3545; color:#fff;"
                            onclick="if(confirm('Are you sure you want to delete this student?')) location.href='StudentController?action=delete&id=${s.studentId}'">
                        🗑 Delete
                    </button>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty studentList}">
        <p style="margin-top:12px; font-size:13px; color:var(--lo-text-muted);">
            No students found. Click <strong>&quot;Add New Student&quot;</strong> to register a learner.
        </p>
    </c:if>
</div>

<script>
    // Simple client-side search (no controller changes needed)
    const searchInput = document.getElementById('studentSearch');
    const table = document.getElementById('studentsTable');
    const rows = table ? table.getElementsByTagName('tr') : [];

    if (searchInput && table) {
        searchInput.addEventListener('input', function () {
            const filter = this.value.toLowerCase();

            // Loop through table rows (skip header)
            for (let i = 1; i < rows.length; i++) {
                const row = rows[i];
                const text = row.textContent.toLowerCase();
                row.style.display = text.includes(filter) ? '' : 'none';
            }
        });
    }
</script>

<%@ include file="footer.jsp" %>
