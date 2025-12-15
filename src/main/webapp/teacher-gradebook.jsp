<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="header.jsp" %>

<style>
    body {
        background: #f1f5f9;
        font-family: 'Segoe UI', sans-serif;
    }

    .gradebook-container {
        max-width: 1100px;
        margin: 30px auto;
        background: white;
        padding: 25px 30px;
        border-radius: 16px;
        box-shadow: 0 8px 20px rgba(0,0,0,0.08);
    }

    h2 {
        margin-bottom: 10px;
        color: #1e3a8a;
        font-weight: 700;
    }

    .subtext {
        color: #64748b;
        margin-bottom: 25px;
    }

    .filters {
        display: flex;
        gap: 20px;
        margin-bottom: 25px;
    }

    .filters select {
        padding: 10px;
        border-radius: 8px;
        border: 1px solid #cbd5e1;
        width: 200px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 10px;
    }

    table th {
        background: #1e40af;
        color: white;
        padding: 10px;
        text-align: left;
        font-size: 13px;
    }

    table td {
        padding: 10px;
        border-bottom: 1px solid #e2e8f0;
    }

    .mark-input {
        width: 70px;
        padding: 5px;
        text-align: center;
        border-radius: 6px;
        border: 1px solid #cbd5e1;
    }

    .letter-box {
        font-weight: bold;
        color: #1e293b;
    }

    .save-btn {
        margin-top: 20px;
        background: #2563eb;
        border: none;
        padding: 12px 22px;
        border-radius: 10px;
        color: white;
        cursor: pointer;
        font-size: 15px;
        font-weight: 600;
    }

    .save-btn:hover {
        background: #1d4ed8;
    }

    .alert {
        padding: 10px;
        background: #fee2e2;
        color: #b91c1c;
        border-radius: 6px;
        margin-bottom: 20px;
        border: 1px solid #fecaca;
    }
</style>

<div class="gradebook-container">

    <h2>📘 My Gradebook</h2>
    <p class="subtext">
        Enter marks for your students. Select a subject to begin.
    </p>

    <!-- ERROR MESSAGE -->
    <c:if test="${not empty msg}">
        <div class="alert">${msg}</div>
    </c:if>

    <!-- =============================
         FILTER BAR (Subject, Term, Assessment)
         ============================= -->
    <form method="get" action="TeacherGradebook">
        <div class="filters">

            <!-- Subject filter -->
            <select name="subjectId" onchange="this.form.submit()">
                <c:forEach var="subj" items="${subjectsForTeacher}">
                    <option value="${subj.subjectId}"
                        ${subj.subjectId == selectedSubjectId ? 'selected' : ''}>
                            ${subj.subjectName}
                    </option>
                </c:forEach>
            </select>

            <!-- Term -->
            <select name="term">
                <option>Term 1</option>
                <option>Term 2</option>
                <option>Term 3</option>
            </select>

            <!-- Assessment type -->
            <select name="assessmentType">
                <option>Test 1</option>
                <option>Test 2</option>
                <option>Midterm</option>
                <option>Final</option>
            </select>

        </div>
    </form>

    <!-- =============================
         STUDENT LIST TABLE
         ============================= -->
    <form method="post" action="TeacherGradebook">
        <input type="hidden" name="action" value="save"/>
        <input type="hidden" name="subjectId" value="${selectedSubjectId}"/>

        <table>
            <thead>
            <tr>
                <th>Student</th>
                <th>Class</th>
                <th>Mark (%)</th>
                <th>Letter</th>
            </tr>
            </thead>

            <tbody>
            <c:forEach var="s" items="${studentsForSubject}">
                <tr>
                    <td>${s.studentName} ${s.studentSurname}</td>
                    <td>${s.className}</td>

                    <td>
                        <input class="mark-input"
                               type="number"
                               min="0" max="100"
                               name="mark_${s.studentId}"
                               oninput="updateLetter(${s.studentId})">
                    </td>

                    <td class="letter-box" id="letter_${s.studentId}">
                        -
                    </td>
                </tr>
            </c:forEach>

            <c:if test="${empty studentsForSubject}">
                <tr>
                    <td colspan="4" style="text-align:center; padding:20px;">
                        No students found for this subject yet.
                    </td>
                </tr>
            </c:if>

            </tbody>
        </table>

        <button class="save-btn" type="submit">
            💾 Save Grades
        </button>

    </form>
</div>

<script>
    // Auto-generate letter grade as teacher types
    function updateLetter(id) {
        let mark = document.querySelector("input[name='mark_" + id + "']").value;
        let letterBox = document.getElementById("letter_" + id);

        if (mark === "" || mark < 0) {
            letterBox.innerText = "-";
            return;
        }

        mark = parseFloat(mark);

        let grade = "";
        if (mark >= 90) grade = "A*";
        else if (mark >= 80) grade = "A";
        else if (mark >= 70) grade = "B";
        else if (mark >= 60) grade = "C";
        else if (mark >= 50) grade = "D";
        else if (mark >= 40) grade = "E";
        else grade = "F";

        letterBox.innerText = grade;
    }
</script>

<%@ include file="footer.jsp" %>
