<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="header.jsp" %>

<div class="lo-card" style="max-width:1200px;margin:25px auto;padding:25px;">
    <h1 style="font-size:24px;margin-bottom:10px;">👩‍🏫 My Students</h1>
    <p style="color:#6b7280;margin-bottom:20px;">
        View the learners enrolled in the subjects you teach.
    </p>

    <!-- SUBJECT FILTER -->
    <form method="get" style="margin-bottom:20px;">
        <label>Select Subject:</label>
        <select name="subjectId" onchange="this.form.submit()" style="padding:8px;border-radius:8px;">
            <option value="">All Subjects</option>
            <c:forEach var="s" items="${subjects}">
                <option value="${s.subjectId}">
                        ${s.subjectName}
                </option>
            </c:forEach>
        </select>
    </form>

    <!-- STUDENTS TABLE -->
    <table class="lo-table" style="width:100%;border-collapse:collapse;">
        <thead>
        <tr style="background:#eff6ff;">
            <th style="padding:10px;">#</th>
            <th style="padding:10px;">Student</th>
            <th style="padding:10px;">Gender</th>
            <th style="padding:10px;">Class</th>
            <th style="padding:10px;">Parent Contact</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="st" items="${students}" varStatus="i">
            <tr>
                <td style="padding:10px;">${i.index + 1}</td>
                <td style="padding:10px;">${st.name} ${st.surname}</td>
                <td style="padding:10px;">${st.gender}</td>
                <td style="padding:10px;">${st.className}</td>
                <td style="padding:10px;">${st.parentContact}</td>
            </tr>
        </c:forEach>

        <c:if test="${empty students}">
            <tr>
                <td colspan="5" style="text-align:center;padding:20px;color:#6b7280;">
                    No students found for this subject.
                </td>
            </tr>
        </c:if>
        </tbody>
    </table>
</div>

<%@ include file="footer.jsp" %>
