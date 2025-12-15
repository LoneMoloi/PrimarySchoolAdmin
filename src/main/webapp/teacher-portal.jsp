<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ include file="header.jsp" %>

<style>
    body {
        background: linear-gradient(to right, #e3f2fd, #ffffff);
        min-height: 100vh;
        margin: 0;
        font-family: 'Segoe UI', sans-serif;
    }

    .lo-teacher-shell {
        max-width: 1200px;
        margin: 30px auto 40px;
        display: grid;
        grid-template-columns: 260px 1fr;
        gap: 24px;
    }

    .lo-teacher-sidebar {
        background: #ffffff;
        border-radius: 22px;
        box-shadow: 0 8px 20px rgba(15, 23, 42, 0.08);
        padding: 20px 18px;
        display: flex;
        flex-direction: column;
        gap: 18px;
    }

    .lo-teacher-sidebar-title {
        font-size: 14px;
        font-weight: 600;
        color: #0f172a;
        display: flex;
        justify-content: space-between;
        align-items: center;
    }

    .lo-teacher-tag {
        font-size: 11px;
        padding: 2px 8px;
        border-radius: 999px;
        background: #e0f2fe;
        color: #0369a1;
    }

    .lo-teacher-sublist {
        list-style: none;
        padding: 0;
        margin: 0;
        display: flex;
        flex-direction: column;
        gap: 6px;
    }

    .lo-teacher-subitem a {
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

    .lo-teacher-subitem a:hover {
        background: #e0f2fe;
    }

    .lo-teacher-subitem a.active {
        background: #1d4ed8;
        color: #ffffff;
    }

    .lo-teacher-subitem span.badge {
        font-size: 11px;
        background: rgba(15, 23, 42, 0.08);
        border-radius: 999px;
        padding: 2px 8px;
    }

    .lo-teacher-main {
        background: #ffffff;
        border-radius: 24px;
        box-shadow: 0 8px 20px rgba(15, 23, 42, 0.08);
        padding: 24px 26px 28px;
    }

    .lo-teacher-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        gap: 12px;
        margin-bottom: 18px;
    }

    .lo-teacher-header h1 {
        margin: 0;
        font-size: 20px;
        color: #0f172a;
        font-weight: 700;
    }

    .lo-teacher-header p {
        margin: 4px 0 0;
        font-size: 13px;
        color: #6b7280;
    }

    .lo-teacher-chip {
        font-size: 11px;
        padding: 4px 10px;
        border-radius: 999px;
        background: #eff6ff;
        color: #1d4ed8;
    }

    .lo-teacher-table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 10px;
        font-size: 13px;
    }

    .lo-teacher-table th,
    .lo-teacher-table td {
        padding: 8px 8px;
        border-bottom: 1px solid #e5e7eb;
        text-align: left;
    }

    .lo-teacher-table th {
        text-transform: uppercase;
        font-size: 11px;
        color: #6b7280;
        background: #f3f4f6;
    }

    .lo-pill-status {
        display: inline-flex;
        align-items: center;
        padding: 2px 8px;
        border-radius: 999px;
        font-size: 11px;
    }

    .lo-pill-status.good {
        background: #ecfdf3;
        color: #15803d;
    }

    .lo-pill-status.warn {
        background: #fef3c7;
        color: #92400e;
    }

    .lo-pill-status.low {
        background: #fef2f2;
        color: #b91c1c;
    }

    .lo-btn-sm {
        display: inline-flex;
        align-items: center;
        gap: 4px;
        padding: 5px 10px;
        border-radius: 999px;
        border: none;
        font-size: 12px;
        cursor: pointer;
        background: #1d4ed8;
        color: #ffffff;
        text-decoration: none;
    }

    .lo-btn-sm:hover {
        background: #1e40af;
    }

    .lo-empty-note {
        font-size: 13px;
        color: #6b7280;
        background: #f3f4f6;
        padding: 12px 14px;
        border-radius: 12px;
        margin-top: 12px;
    }

    @media (max-width: 900px) {
        .lo-teacher-shell {
            grid-template-columns: 1fr;
        }
    }
</style>

<div class="lo-teacher-shell">
    <!-- =============== SIDEBAR (subjects) =============== -->
    <aside class="lo-teacher-sidebar">
        <div class="lo-teacher-sidebar-title">
            <span>My Subjects</span>
            <span class="lo-teacher-tag">Teacher Portal</span>
        </div>

        <c:if test="${empty subjectsForTeacher}">
            <div class="lo-empty-note">
                You haven&apos;t been assigned any subjects yet. Please contact the administrator.
            </div>
        </c:if>

        <ul class="lo-teacher-sublist">
            <c:forEach var="sub" items="${subjectsForTeacher}">
                <li class="lo-teacher-subitem">
                    <a href="TeacherPortal?subjectId=${sub.subjectId}"
                       class="<c:if test='${selectedSubjectId == sub.subjectId}'>active</c:if>">
                        <span>${sub.subjectName}</span>
                        <span class="badge">View</span>
                    </a>
                </li>
            </c:forEach>
        </ul>
    </aside>

    <!-- =============== MAIN PANEL =============== -->
    <main class="lo-teacher-main">
        <c:choose>
            <c:when test="${empty selectedSubjectId || selectedSubject == null}">
                <h2 style="margin-top:0;">No subject selected</h2>
                <p style="font-size:13px; color:#6b7280;">
                    Please choose a subject from the left to see your learners.
                </p>
            </c:when>

            <c:otherwise>
                <div class="lo-teacher-header">
                    <div>
                        <h1>${selectedSubject.subjectName}</h1>
                        <p>
                            Learners enrolled in this subject for Little Oaks Primary School.
                        </p>
                    </div>
                    <div>
                        <div class="lo-teacher-chip">
                            👩‍🏫 ${teacher.fullName != null ? teacher.fullName : (teacher.name + ' ' + teacher.surname)}
                        </div>
                    </div>
                </div>

                <!-- Performance Statistics Cards -->
                <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 16px; margin-bottom: 24px;">
                    <c:if test="${not empty subjectPerformance}">
                        <div style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 20px; border-radius: 12px;">
                            <div style="font-size: 12px; opacity: 0.9; margin-bottom: 8px;">Subject Average</div>
                            <div style="font-size: 32px; font-weight: 700;">
                                <fmt:formatNumber value="${subjectPerformance.averageMark}" maxFractionDigits="1"/>%
                            </div>
                        </div>
                    </c:if>
                    <c:if test="${not empty topStudent}">
                        <div style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%); color: white; padding: 20px; border-radius: 12px;">
                            <div style="font-size: 12px; opacity: 0.9; margin-bottom: 8px;">🏆 Top Performer</div>
                            <div style="font-size: 16px; font-weight: 600; margin-bottom: 4px;">${topStudent.studentName}</div>
                            <div style="font-size: 20px; font-weight: 700;">
                                <fmt:formatNumber value="${topStudent.averageMark}" maxFractionDigits="1"/>%
                            </div>
                        </div>
                    </c:if>
                    <div style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%); color: white; padding: 20px; border-radius: 12px;">
                        <div style="font-size: 12px; opacity: 0.9; margin-bottom: 8px;">Total Students</div>
                        <div style="font-size: 32px; font-weight: 700;">${fn:length(studentsForSubject)}</div>
                    </div>
                    <div style="background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%); color: white; padding: 20px; border-radius: 12px;">
                        <div style="font-size: 12px; opacity: 0.9; margin-bottom: 8px;">Total Grades</div>
                        <div style="font-size: 32px; font-weight: 700;">${fn:length(gradesForSubject)}</div>
                    </div>
                </div>

                <!-- Quick Actions -->
                <div style="margin-bottom: 20px; display: flex; gap: 12px; flex-wrap: wrap;">
                    <a href="TeacherGradebook?subjectId=${selectedSubjectId}" 
                       style="display: inline-flex; align-items: center; gap: 6px; padding: 10px 16px; background: #1d4ed8; color: white; text-decoration: none; border-radius: 8px; font-size: 13px; font-weight: 500;">
                        📘 Open Gradebook
                    </a>
                    <a href="TeacherGradebook?subjectId=${selectedSubjectId}" 
                       style="display: inline-flex; align-items: center; gap: 6px; padding: 10px 16px; background: #059669; color: white; text-decoration: none; border-radius: 8px; font-size: 13px; font-weight: 500;">
                        ➕ Add Grades
                    </a>
                </div>

                <c:if test="${empty studentsForSubject}">
                    <div class="lo-empty-note">
                        There are currently no learners enrolled for this subject yet.
                    </div>
                </c:if>

                <c:if test="${not empty studentsForSubject}">
                    <table class="lo-teacher-table">
                        <thead>
                        <tr>
                            <th>Learner</th>
                            <th>Class</th>
                            <th>Guardian</th>
                            <th>Contact</th>
                            <th>Subject Avg (%)</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach var="st" items="${studentsForSubject}">
                            <tr>
                                <td><strong>${st.studentName}</strong></td>
                                <td>${st.className}</td>
                                <td>${st.guardianName}</td>
                                <td>${st.guardianContact}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${st.averageGrade != null}">
                                            <strong style="color: #1d4ed8;">
                                                <fmt:formatNumber value="${st.averageGrade}" maxFractionDigits="1"/>%
                                            </strong>
                                        </c:when>
                                        <c:otherwise>
                                            <span style="color: #9ca3af;">N/A</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${st.averageGrade == null}">
                                            <span class="lo-pill-status warn">No grades</span>
                                        </c:when>
                                        <c:when test="${st.averageGrade >= 70}">
                                            <span class="lo-pill-status good">On track</span>
                                        </c:when>
                                        <c:when test="${st.averageGrade >= 50}">
                                            <span class="lo-pill-status warn">Keep supporting</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="lo-pill-status low">At risk</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <div style="display: flex; gap: 6px; flex-wrap: wrap;">
                                        <a class="lo-btn-sm" 
                                           href="TeacherGradebook?subjectId=${selectedSubjectId}&studentId=${st.studentId}"
                                           style="font-size: 11px; padding: 4px 8px;">
                                            📝 Grade
                                        </a>
                                        <a class="lo-btn-sm" 
                                           href="TeacherPortal?action=viewGrades&studentId=${st.studentId}&subjectId=${selectedSubjectId}"
                                           target="_blank"
                                           style="font-size: 11px; padding: 4px 8px; background: #059669; text-decoration: none;">
                                            👁️ View
                                        </a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </c:if>

                <!-- Grades Display Section -->
                <c:if test="${not empty gradesForSubject}">
                    <div style="margin-top: 32px; padding-top: 24px; border-top: 2px solid #e5e7eb;">
                        <h3 style="margin: 0 0 16px 0; font-size: 18px; color: #0f172a;">📊 All Grades for ${selectedSubject.subjectName}</h3>
                        <div style="overflow-x: auto;">
                            <table class="lo-teacher-table" style="font-size: 12px;">
                                <thead>
                                <tr>
                                    <th>Student</th>
                                    <th>Class</th>
                                    <th>Term</th>
                                    <th>Assessment</th>
                                    <th>Mark</th>
                                    <th>Letter</th>
                                    <th>Date</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="grade" items="${gradesForSubject}">
                                    <tr>
                                        <td>${grade.studentName}</td>
                                        <td>${grade.className}</td>
                                        <td>${grade.term}</td>
                                        <td>${grade.assessmentType}</td>
                                        <td><strong><fmt:formatNumber value="${grade.mark}" maxFractionDigits="1"/>%</strong></td>
                                        <td>
                                            <span style="font-weight: 600; color: 
                                                <c:choose>
                                                    <c:when test="${grade.mark >= 80}">#059669</c:when>
                                                    <c:when test="${grade.mark >= 70}">#2563eb</c:when>
                                                    <c:when test="${grade.mark >= 50}">#d97706</c:when>
                                                    <c:otherwise>#dc2626</c:otherwise>
                                                </c:choose>;">
                                                ${grade.letterGrade}
                                            </span>
                                        </td>
                                        <td>
                                            <fmt:formatDate value="${grade.recordedAt}" pattern="MMM dd, yyyy"/>
                                        </td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </c:if>
            </c:otherwise>
        </c:choose>
    </main>
</div>


<%@ include file="footer.jsp" %>
