<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.primaryschooladmin.model.beans.User" %>
<%@ include file="header.jsp" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String role = user.getRole();
%>

<%-- =========================
     ADMIN DASHBOARD VIEW
   ========================= --%>
<% if ("ADMIN".equalsIgnoreCase(role)) { %>

<div class="lo-card">
    <div class="lo-dashboard-hero">
        <div class="lo-dashboard-hero-main">
            <div class="lo-dashboard-hero-badge">
                🌳 Little Oaks Admin
                <span style="font-size:11px; opacity:0.8;">Control Center</span>
            </div>
            <h1 class="lo-dashboard-hero-title">
                Welcome, <%= user.getUsername() %> 👋
            </h1>
            <p class="lo-dashboard-hero-subtitle">
                Manage students, teachers, classes, subjects and grades for Little Oaks Primary School.
            </p>
        </div>
        <div style="text-align:right; font-size:12px; color:var(--lo-text-muted);">
            <div>Role: <strong>Administrator</strong></div>
            <div>School: Little Oaks Primary School</div>
        </div>
    </div>

    <div class="lo-dashboard-grid">
        <div class="lo-dashboard-card" onclick="location.href='StudentController'">
            <div class="lo-dashboard-card-icon lo-icon-blue">
                👩‍🎓
            </div>
            <div class="lo-dashboard-card-title">Manage Students</div>
            <div class="lo-dashboard-card-text">
                Register new learners, update details, assign them to classes and track their status.
            </div>
        </div>

        <div class="lo-dashboard-card" onclick="location.href='TeacherController'">
            <div class="lo-dashboard-card-icon lo-icon-green">
                👩‍🏫
            </div>
            <div class="lo-dashboard-card-title">Manage Teachers</div>
            <div class="lo-dashboard-card-text">
                Add and maintain teacher records and link them to subjects and classes.
            </div>
        </div>

        <div class="lo-dashboard-card" onclick="location.href='ClassController'">
            <div class="lo-dashboard-card-icon lo-icon-yellow">
                🏫
            </div>
            <div class="lo-dashboard-card-title">Manage Classes</div>
            <div class="lo-dashboard-card-text">
                Create and organize classes &amp; year groups for Little Oaks learners.
            </div>
        </div>

        <div class="lo-dashboard-card" onclick="location.href='SubjectController'">
            <div class="lo-dashboard-card-icon lo-icon-purple">
                📚
            </div>
            <div class="lo-dashboard-card-title">Manage Subjects</div>
            <div class="lo-dashboard-card-text">
                Define subjects and assign them to the appropriate teachers.
            </div>
        </div>

        <div class="lo-dashboard-card" onclick="location.href='GradeController'">
            <div class="lo-dashboard-card-icon lo-icon-red">
                🧮
            </div>
            <div class="lo-dashboard-card-title">Grades &amp; Assessment</div>
            <div class="lo-dashboard-card-text">
                Record and review learners' marks and letter grades across all subjects.
            </div>
        </div>


        <div class="lo-dashboard-card" onclick="location.href='ReportsController'">
            <div class="lo-dashboard-card-icon lo-icon-blue">
                📊
            </div>
            <div class="lo-dashboard-card-title">Reports &amp; Analytics</div>
            <div class="lo-dashboard-card-text">
                View summarized performance and generate school-wide reports.
            </div>
        </div>
    </div>
</div>

<%-- =========================
     TEACHER DASHBOARD VIEW
   ========================= --%>
<% } else if ("TEACHER".equalsIgnoreCase(role)) { %>

<div class="lo-card">
    <div class="lo-dashboard-hero">
        <div class="lo-dashboard-hero-main">
            <div class="lo-dashboard-hero-badge">
                👩‍🏫 Teacher Portal
            </div>
            <h1 class="lo-dashboard-hero-title">
                Welcome, <%= user.getUsername() %>
            </h1>
            <p class="lo-dashboard-hero-subtitle">
                View your students and capture their grades for the subjects you teach.
            </p>
        </div>
    </div>

    <div class="lo-dashboard-card" onclick="location.href='GradeController'">
        <div class="lo-dashboard-card-icon lo-icon-red">
            🧮
        </div>
        <div class="lo-dashboard-card-title">Grades &amp; Assessment</div>
        <div class="lo-dashboard-card-text">
            Record and review learners' marks and letter grades across all subjects.
        </div>
    </div>

    <div class="lo-dashboard-card" onclick="location.href='ReportsController'">
        <div class="lo-dashboard-card-icon lo-icon-blue">
            📊
        </div>
        <div class="lo-dashboard-card-title">Reports &amp; Analytics</div>
        <div class="lo-dashboard-card-text">
            View summarized performance and generate school-wide reports.
        </div>
    </div>


</div>

<%-- =========================
     PARENT DASHBOARD VIEW
   ========================= --%>
<% } else if ("PARENT".equalsIgnoreCase(role)) { %>

<div class="lo-card">
    <div class="lo-dashboard-hero">
        <div class="lo-dashboard-hero-main">
            <div class="lo-dashboard-hero-badge">
                👨‍👩‍👧 Parent Portal
            </div>
            <h1 class="lo-dashboard-hero-title">
                Welcome, <%= user.getUsername() %>
            </h1>
            <p class="lo-dashboard-hero-subtitle">
                View your child’s progress, grades and class information at Little Oaks.
            </p>
        </div>
    </div>

    <div class="lo-dashboard-grid">
        <div class="lo-dashboard-card" onclick="location.href='ParentPortal'">
            <div class="lo-dashboard-card-icon lo-icon-green">
                📖
            </div>
            <div class="lo-dashboard-card-title">My Child&apos;s Progress</div>
            <div class="lo-dashboard-card-text">
                See your child’s grades and academic performance across all subjects.
            </div>
        </div>
    </div>
</div>

<% } %>

<%@ include file="footer.jsp" %>
