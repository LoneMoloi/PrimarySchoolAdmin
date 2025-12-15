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
            <c:when test="${not empty subject}">Edit Subject ✏️</c:when>
            <c:otherwise>Add New Subject 📚</c:otherwise>
        </c:choose>
    </h2>

    <c:if test="${not empty errorMessage}">
        <div style="background:#f8d7da; color:#842029; padding:10px; border-radius:8px;
                    border:1px solid #f5c2c7; font-size:13px; margin-bottom:12px; text-align:center;">
                ${errorMessage}
        </div>
    </c:if>

    <form action="SubjectController" method="post">
        <c:choose>
            <c:when test="${not empty subject}">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="subjectId" value="${subject.subjectId}">
            </c:when>
            <c:otherwise>
                <input type="hidden" name="action" value="insert">
            </c:otherwise>
        </c:choose>

        <div class="lo-form-group">
            <label>Subject Name *</label>
            <input type="text" name="subjectName" class="lo-input" required
                   value="<c:choose>
                            <c:when test='${not empty subject}'>${subject.subjectName}</c:when>
                            <c:when test='${not empty subjectName}'>${subjectName}</c:when>
                            <c:otherwise></c:otherwise>
                          </c:choose>">
        </div>

        <div class="lo-form-group">
            <label>Assign Teacher *</label>
            <select name="teacherId" class="lo-select" required>
                <option value="" disabled
                        <c:if test='${empty subject && empty subject.teacherId}'>selected</c:if>>
                    -- Select Teacher --
                </option>
                <c:forEach var="t" items="${teachers}">
                    <option value="${t.teacherId}"
                            <c:if test="${not empty subject && subject.teacherId == t.teacherId}">selected</c:if>>
                            ${t.name} ${t.surname}
                    </option>
                </c:forEach>
            </select>
        </div>

        <button type="submit" class="lo-btn lo-btn-primary" style="width:100%; margin-top:10px;">
            Save Subject
        </button>

        <button type="button" class="lo-btn lo-btn-outline" style="width:100%; margin-top:8px;"
                onclick="location.href='SubjectController'">
            Cancel
        </button>
    </form>
</div>

<%@ include file="footer.jsp" %>
