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

<div class="lo-form-card">
    <h2 class="lo-form-title">
        <c:choose>
            <c:when test="${not empty gradeItem}">Edit Grade ✏️</c:when>
            <c:otherwise>Add Grade 🧮</c:otherwise>
        </c:choose>
    </h2>

    <form action="GradeController" method="post">
        <c:choose>
            <c:when test="${not empty gradeItem}">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="gradeId" value="${gradeItem.gradeId}">
            </c:when>
            <c:otherwise>
                <input type="hidden" name="action" value="insert">
            </c:otherwise>
        </c:choose>

        <!-- Student -->
        <div class="lo-form-group">
            <label>Learner *</label>
            <select name="studentId" class="lo-select" required>
                <option value="" disabled
                        <c:if test='${empty gradeItem}'>selected</c:if>>
                    -- Select Learner --
                </option>
                <c:forEach var="s" items="${students}">
                    <option value="${s.studentId}"
                            <c:if test='${not empty gradeItem && gradeItem.studentId == s.studentId}'>selected</c:if>>
                            ${s.name} ${s.surname}
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- Class -->
        <div class="lo-form-group">
            <label>Class *</label>
            <select name="classId" class="lo-select" required>
                <option value="" disabled
                        <c:if test='${empty gradeItem}'>selected</c:if>>
                    -- Select Class --
                </option>
                <c:forEach var="c" items="${classes}">
                    <option value="${c.classId}"
                            <c:if test='${not empty gradeItem && gradeItem.classId == c.classId}'>selected</c:if>>
                            ${c.className}
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- Subject -->
        <div class="lo-form-group">
            <label>Subject *</label>
            <select name="subjectId" class="lo-select" required>
                <option value="" disabled
                        <c:if test='${empty gradeItem}'>selected</c:if>>
                    -- Select Subject --
                </option>
                <c:forEach var="sub" items="${subjects}">
                    <option value="${sub.subjectId}"
                            <c:if test='${not empty gradeItem && gradeItem.subjectId == sub.subjectId}'>selected</c:if>>
                            ${sub.subjectName}
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- Teacher -->
        <div class="lo-form-group">
            <label>Teacher *</label>
            <select name="teacherId" class="lo-select" required>
                <option value="" disabled
                        <c:if test='${empty gradeItem}'>selected</c:if>>
                    -- Select Teacher --
                </option>
                <c:forEach var="t" items="${teachers}">
                    <option value="${t.teacherId}"
                            <c:if test='${not empty gradeItem && gradeItem.teacherId == t.teacherId}'>selected</c:if>>
                            ${t.name} ${t.surname}
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- Term -->
        <div class="lo-form-group">
            <label>Term *</label>
            <select name="term" class="lo-select" required>
                <option value="" disabled
                        <c:if test='${empty gradeItem}'>selected</c:if>>
                    -- Select Term --
                </option>
                <option value="Term 1"
                        <c:if test='${not empty gradeItem && gradeItem.term == "Term 1"}'>selected</c:if>>
                    Term 1
                </option>
                <option value="Term 2"
                        <c:if test='${not empty gradeItem && gradeItem.term == "Term 2"}'>selected</c:if>>
                    Term 2
                </option>
                <option value="Term 3"
                        <c:if test='${not empty gradeItem && gradeItem.term == "Term 3"}'>selected</c:if>>
                    Term 3
                </option>
            </select>
        </div>

        <!-- Assessment Type -->
        <div class="lo-form-group">
            <label>Assessment Type *</label>
            <select name="assessmentType" class="lo-select" required>
                <option value="Test 1"
                        <c:if test='${not empty gradeItem && gradeItem.assessmentType == "Test 1"}'>selected</c:if>>
                    Test 1
                </option>
                <option value="Test 2"
                        <c:if test='${not empty gradeItem && gradeItem.assessmentType == "Test 2"}'>selected</c:if>>
                    Test 2
                </option>
                <option value="Midterm"
                        <c:if test='${not empty gradeItem && gradeItem.assessmentType == "Midterm"}'>selected</c:if>>
                    Midterm
                </option>
                <option value="Final"
                        <c:if test='${empty gradeItem || gradeItem.assessmentType == "Final"}'>selected</c:if>>
                    Final
                </option>
            </select>
        </div>

        <!-- Mark -->
        <div class="lo-form-group">
            <label>Mark (%) *</label>
            <input type="number" step="0.01" min="0" max="100"
                   name="mark" class="lo-input" required
                   value="<c:if test='${not empty gradeItem}'>${gradeItem.mark}</c:if>">
            <small style="font-size:11px; color:var(--lo-text-muted);">
                Letter grade (A*, A, B, C, D, E, F) is calculated automatically.
            </small>
        </div>

        <button type="submit" class="lo-btn lo-btn-primary" style="width:100%; margin-top:10px;">
            Save Grade
        </button>

        <button type="button" class="lo-btn lo-btn-outline" style="width:100%; margin-top:8px;"
                onclick="location.href='GradeController'">
            Cancel
        </button>
    </form>
</div>

<%@ include file="footer.jsp" %>
