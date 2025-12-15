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
            <div class="lo-dashboard-hero-badge">🏫 Manage Classes</div>
            <h1 class="lo-dashboard-hero-title">Classrooms</h1>
            <p class="lo-dashboard-hero-subtitle">
                Manage school classes offered at Little Oaks for each academic year.
            </p>
        </div>

        <div style="text-align:right; font-size:12px; color:var(--lo-text-muted);">
            Dashboard / <strong>Classes</strong><br>
            Role: <strong><%= user.getRole() %></strong>
        </div>
    </div>

    <!-- Action Row -->
    <div style="display:flex; justify-content:space-between; margin-bottom:15px; flex-wrap:wrap;">
        <button class="lo-btn lo-btn-primary" onclick="location.href='add-class.jsp'">➕ Add Class</button>

        <div style="display:flex; align-items:center; gap:8px;">
            <label style="font-size:12px; color:var(--lo-text-muted);">Search:</label>
            <input id="classSearch" class="lo-input" placeholder="Search class name or year..." style="max-width:260px;">
        </div>
    </div>

    <table class="lo-table" id="classesTable">
        <thead>
        <tr>
            <th>ID</th>
            <th>Class Name</th>
            <th>Year</th>
            <th style="width:130px;">Actions</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="cItem" items="${classList}">
            <tr>
                <td>${cItem.classId}</td>
                <td>${cItem.className}</td>
                <td>${cItem.year}</td>

                <td>
                    <button class="lo-btn lo-btn-outline"
                            style="font-size:11px;"
                            onclick="location.href='ClassController?action=edit&id=${cItem.classId}'">
                        ✏️ Edit
                    </button>

                    <button class="lo-btn lo-btn-primary"
                            style="font-size:11px; background:#dc3545;"
                            onclick="if(confirm('Delete this class?')) location.href='ClassController?action=delete&id=${cItem.classId}'">
                        🗑 Delete
                    </button>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty classList}">
        <p style="color:var(--lo-text-muted); margin-top:12px;">No classes found.</p>
    </c:if>
</div>

<script>
    const input = document.getElementById('classSearch');
    const table = document.getElementById('classesTable');
    const rows = table.getElementsByTagName('tr');

    input.addEventListener('input', function () {
        const filter = this.value.toLowerCase();

        for (let i = 1; i < rows.length; i++) {
            const row = rows[i];
            const text = row.textContent.toLowerCase();
            row.style.display = text.includes(filter) ? '' : 'none';
        }
    });
</script>

<%@ include file="footer.jsp" %>
