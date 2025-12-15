<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ page import="com.example.primaryschooladmin.model.beans.User" %>
<%@ include file="header.jsp" %>

<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<style>
    .lo-parent-shell {
        max-width: 1200px;
        margin: 30px auto 40px;
        display: grid;
        grid-template-columns: 260px 1fr;
        gap: 24px;
    }
    .lo-parent-sidebar {
        background: #ffffff;
        border-radius: 22px;
        box-shadow: 0 8px 20px rgba(15,23,42,0.08);
        padding: 20px 18px;
        display: flex;
        flex-direction: column;
        gap: 16px;
    }
    .lo-parent-sidebar-title {
        font-size: 14px;
        font-weight: 600;
        color: #0f172a;
        display: flex;
        justify-content: space-between;
        align-items: center;
    }
    .lo-parent-tag {
        font-size: 11px;
        padding: 2px 8px;
        border-radius: 999px;
        background: #fee2e2;
        color: #b91c1c;
    }
    .lo-child-list {
        list-style: none;
        padding: 0;
        margin: 0;
        display: flex;
        flex-direction: column;
        gap: 6px;
    }
    .lo-child-list a {
        display: flex;
        justify-content: space-between;
        align-items: center;
        text-decoration: none;
        font-size: 13px;
        padding: 8px 10px;
        border-radius: 999px;
        color: #0f172a;
        background: #f3f4f6;
        transition: all 0.2s ease;
    }
    .lo-child-list a:hover {
        background: #e0f2fe;
    }
    .lo-child-list a.active {
        background: #1d4ed8;
        color: #ffffff;
    }
    .lo-parent-main {
        background: #ffffff;
        border-radius: 24px;
        box-shadow: 0 8px 20px rgba(15,23,42,0.08);
        padding: 24px 26px 28px;
    }
    .lo-parent-header {
        display: flex;
        justify-content: space-between;
        gap: 12px;
        align-items: center;
        margin-bottom: 16px;
    }
    .lo-parent-header h1 {
        margin: 0;
        font-size: 20px;
        color: #0f172a;
        font-weight: 700;
    }
    .lo-parent-header p {
        margin: 4px 0 0;
        font-size: 13px;
        color: #6b7280;
    }
    .lo-chip {
        font-size: 11px;
        padding: 4px 10px;
        border-radius: 999px;
        background: #fef3c7;
        color: #92400e;
    }
    .lo-parent-table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 10px;
        font-size: 13px;
    }
    .lo-parent-table th,
    .lo-parent-table td {
        padding: 7px 8px;
        border-bottom: 1px solid #e5e7eb;
        text-align: left;
    }
    .lo-parent-table th {
        text-transform: uppercase;
        font-size: 11px;
        color: #6b7280;
        background: #f3f4f6;
    }
    .lo-pill-status {
        display: inline-flex;
        padding: 2px 8px;
        border-radius: 999px;
        font-size: 11px;
    }
    .lo-pill-status.good {
        background: #ecfdf3;
        color: #15803d;
    }
    .lo-pill-status.mid {
        background: #fef3c7;
        color: #92400e;
    }
    .lo-pill-status.low {
        background: #fee2e2;
        color: #b91c1c;
    }
    .lo-empty {
        font-size: 13px;
        color: #6b7280;
        background: #f3f4f6;
        padding: 12px 14px;
        border-radius: 12px;
        margin-top: 12px;
    }
    @media (max-width: 900px) {
        .lo-parent-shell {
            grid-template-columns: 1fr;
        }
    }
</style>

<div class="lo-parent-shell">

    <!-- SIDEBAR – children list -->
    <aside class="lo-parent-sidebar">
        <div class="lo-parent-sidebar-title">
            <span>My Children</span>
            <span class="lo-parent-tag">Parent Portal</span>
        </div>

        <c:if test="${empty children}">
            <div class="lo-empty">
                No learners are linked to this parent account yet.
            </div>
        </c:if>

        <ul class="lo-child-list">
            <c:forEach var="ch" items="${children}">
                <li>
                    <a href="ParentPortal?childId=${ch.studentId}"
                       class="<c:if test='${selectedChildId == ch.studentId}'>active</c:if>">
                        <span>${ch.name} ${ch.surname}</span>
                        <span style="font-size:11px;">View</span>
                    </a>
                </li>
            </c:forEach>
        </ul>
    </aside>

    <!-- MAIN – selected child + grades -->
    <main class="lo-parent-main">
        <c:choose>
            <c:when test="${selectedChild == null}">
                <h2 style="margin-top:0;">No learner selected</h2>
                <p style="font-size:13px; color:#6b7280;">
                    Choose a child from the left to view their grades and progress.
                </p>
            </c:when>

            <c:otherwise>
                <div class="lo-parent-header">
                    <div>
                        <h1>${selectedChild.name} ${selectedChild.surname}</h1>
                        <p>
                            Class:
                            <strong>
                                <c:out value="${selectedChild.className != null ? selectedChild.className : 'Not assigned'}"/>
                            </strong>
                            &nbsp;&middot;&nbsp;
                            Average:
                            <strong>
                                <c:choose>
                                    <c:when test="${selectedChild.averageGrade != null}">
                                        <fmt:formatNumber value="${selectedChild.averageGrade}" maxFractionDigits="1"/>%
                                    </c:when>
                                    <c:otherwise>N/A</c:otherwise>
                                </c:choose>
                            </strong>
                        </p>
                    </div>
                    <div>
                        <span class="lo-chip">
                            👤 Logged in as: <%= user.getUsername() %>
                        </span>
                    </div>
                </div>

                <c:if test="${empty childGrades}">
                    <div class="lo-empty">
                        There are no recorded grades for this learner yet.
                    </div>
                </c:if>

                <c:if test="${not empty childGrades}">
                    <table class="lo-parent-table">
                        <thead>
                        <tr>
                            <th>Subject</th>
                            <th>Term</th>
                            <th>Assessment</th>
                            <th>Teacher</th>
                            <th>Mark (%)</th>
                            <th>Letter</th>
                            <th>Status</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="g" items="${childGrades}">
                            <tr>
                                <td>${g.subjectName}</td>
                                <td>${g.term}</td>
                                <td>${g.assessmentType}</td>
                                <td>
                                    <c:out value="${g.teacherName != null ? g.teacherName : '—'}"/>
                                </td>
                                <td>
                                    <fmt:formatNumber value="${g.mark}" maxFractionDigits="1"/>%
                                </td>
                                <td>${g.letterGrade}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${g.mark >= 70}">
                                            <span class="lo-pill-status good">On track</span>
                                        </c:when>
                                        <c:when test="${g.mark >= 50}">
                                            <span class="lo-pill-status mid">Needs support</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="lo-pill-status low">At risk</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </c:if>
            </c:otherwise>
        </c:choose>
    </main>
</div>

<%@ include file="footer.jsp" %>
