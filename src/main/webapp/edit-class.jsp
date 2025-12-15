<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<div class="lo-form-card">
    <h2 class="lo-form-title">Edit Class ✏️</h2>
    <p style="text-align:center; color:var(--lo-text-muted); font-size:12px;">
        Update classroom information.
    </p>

    <form action="ClassController" method="post">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="classId" value="${classItem.classId}">

        <div class="lo-form-group">
            <label>Class Name *</label>
            <input name="class_name" class="lo-input" value="${classItem.className}" required>
        </div>

        <div class="lo-form-group">
            <label>Year *</label>
            <input name="year" type="number" class="lo-input" value="${classItem.year}" required>
        </div>

        <button class="lo-btn lo-btn-primary" style="width:100%;">Update Class</button>
        <button onclick="location.href='ClassController'" type="button"
                class="lo-btn lo-btn-outline" style="width:100%; margin-top:8px;">
            Cancel
        </button>
    </form>
</div>

<%@ include file="footer.jsp" %>
