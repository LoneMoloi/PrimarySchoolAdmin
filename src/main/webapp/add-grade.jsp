<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ include file="header.jsp" %>

<style>
    body { background: #f9fbff; display:flex; align-items:center; justify-content:center; height:100vh; margin:0; }
    .form-card { background:#fff; padding:35px; border-radius:20px;
        box-shadow:0 4px 15px rgba(0,0,0,0.1); width:480px; font-family:'Segoe UI'; }
    .form-control { width:100%; padding:10px; border-radius:10px; margin-bottom:15px; border:1px solid #ccc; }
    .btn-primary { width:100%; padding:10px; border-radius:25px; background:#0d6efd; color:#fff; border:none; }
</style>

<div class="form-card">
    <h3 style="color:#003366; text-align:center; margin-bottom:20px;">Add Grade</h3>

    <form action="GradeController" method="post">
        <input type="hidden" name="action" value="insert">

        <label>Student</label>
        <select name="studentId" class="form-control" required>
            <c:forEach var="s" items="${students}">
                <option value="${s.studentId}">${s.name} ${s.surname}</option>
            </c:forEach>
        </select>

        <label>Subject</label>
        <select name="subjectId" class="form-control" required>
            <c:forEach var="sub" items="${subjects}">
                <option value="${sub.subjectId}">${sub.subjectName}</option>
            </c:forEach>
        </select>

        <label>Teacher</label>
        <select name="teacherId" class="form-control" required>
            <c:forEach var="t" items="${teachers}">
                <option value="${t.teacherId}">${t.name} ${t.surname}</option>
            </c:forEach>
        </select>

        <label>Class</label>
        <select name="classId" class="form-control" required>
            <c:forEach var="c" items="${classes}">
                <option value="${c.classId}">${c.className}</option>
            </c:forEach>
        </select>

        <label>Term</label>
        <select name="term" class="form-control" required>
            <option value="Term 1">Term 1</option>
            <option value="Term 2">Term 2</option>
            <option value="Term 3">Term 3</option>
        </select>

        <label>Assessment Type</label>
        <select name="assessmentType" class="form-control" required>
            <option value="Test 1">Test 1</option>
            <option value="Test 2">Test 2</option>
            <option value="Midterm">Midterm</option>
            <option value="Final">Final</option>
        </select>

        <label>Mark (0 - 100)</label>
        <input type="number" step="0.01" min="0" max="100" name="mark" class="form-control" required>

        <button type="submit" class="btn-primary">Save Grade</button>
    </form>
</div>

<%@ include file="footer.jsp" %>
