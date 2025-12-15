<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="container p-5">
    <h2 class="text-center mb-4">📘 Student Academic Report</h2>

    <table class="table table-bordered">
        <thead class="table-primary">
        <tr>
            <th>Subject</th>
            <th>Mark</th>
            <th>Grade</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="g" items="${grades}">
            <tr>
                <td>${g.subjectName}</td>
                <td>${g.mark}</td>
                <td>${g.letterGrade}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <button class="btn btn-secondary" onclick="history.back()">⬅ Back</button>
</div>

<%@ include file="footer.jsp" %>
