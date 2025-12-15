<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<div class="lo-form-card">
    <h2 class="lo-form-title">Add Teacher 👩‍🏫</h2>
    <p style="font-size:12px; color:var(--lo-text-muted); text-align:center; margin-bottom:16px;">
        Register a new teacher into Little Oaks Primary School.
    </p>

    <form action="TeacherController" method="post">
        <input type="hidden" name="action" value="insert">

        <div class="lo-form-group">
            <label>First Name *</label>
            <input type="text" name="name" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Surname *</label>
            <input type="text" name="surname" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Gender *</label>
            <select name="gender" class="lo-select" required>
                <option disabled selected>Select gender</option>
                <option>Male</option>
                <option>Female</option>
                <option>Other</option>
            </select>
        </div>

        <div class="lo-form-group">
            <label>Date of Birth *</label>
            <input type="date" name="dob" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Contact Number *</label>
            <input type="text" name="contactNo" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Address *</label>
            <input type="text" name="address" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Qualifications *</label>
            <textarea name="qualifications" class="lo-input" rows="2" required></textarea>
        </div>

        <div class="lo-form-group">
            <label>Join Date *</label>
            <input type="date" name="joinDate" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Username (for login) *</label>
            <input type="text" name="username" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Password *</label>
            <input type="password" name="password" class="lo-input" required>
        </div>

        <div class="lo-form-group">
            <label>Email *</label>
            <input type="email" name="email" class="lo-input" required>
        </div>


        <button class="lo-btn lo-btn-primary" style="width:100%; margin-top:10px;">Save Teacher</button>
        <button type="button" class="lo-btn lo-btn-outline" style="width:100%; margin-top:8px;"
                onclick="location.href='TeacherController'">
            Cancel
        </button>
    </form>
</div>

<%@ include file="footer.jsp" %>
