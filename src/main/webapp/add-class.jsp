<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<div class="lo-form-card">
    <h2 class="lo-form-title">Add Class 🏫</h2>

    <form action="ClassController" method="post">
        <input type="hidden" name="action" value="insert">

        <div class="lo-form-group">
            <label>Class Name *</label>
            <input type="text" name="class_name" class="lo-input" placeholder="e.g. Standard 1" required>
        </div>

        <div class="lo-form-group">
            <label>Year *</label>
            <input type="number" name="year" class="lo-input" placeholder="e.g. 2025" required>
        </div>

        <button class="lo-btn lo-btn-primary" style="width:100%;">Save Class</button>

        <button type="button" class="lo-btn lo-btn-outline" style="width:100%; margin-top:10px;"
                onclick="location.href='ClassController'">
            Cancel
        </button>
    </form>
</div>

<%@ include file="footer.jsp" %>
