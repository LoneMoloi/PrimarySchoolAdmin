<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<div class="lo-content" style="display:flex; justify-content:center; align-items:center; min-height:70vh;">

    <div class="lo-form-card">
        <h2 class="lo-form-title">Create an Account 🌱</h2>

        <form action="auth" method="post">
            <input type="hidden" name="action" value="register">

            <div class="lo-form-group">
                <label>Username</label>
                <input type="text" name="username" class="lo-input" placeholder="Choose a username" required>
            </div>

            <div class="lo-form-group">
                <label>Password</label>
                <input type="password" name="password" class="lo-input" placeholder="Create a password" required>
            </div>

            <div class="lo-form-group">
                <label>Email Address</label>
                <input type="email" name="email" class="lo-input" placeholder="example@mail.com" required>
            </div>

            <div class="lo-form-group">
                <label>Select Account Type</label>
                <select name="role" class="lo-select" required>
                    <option value="PARENT">Parent</option>
                    <option value="TEACHER">Teacher</option>
                    <option value="ADMIN">Admin</option>
                </select>
            </div>

            <button type="submit" class="lo-btn lo-btn-primary" style="width:100%; margin-top:10px;">
                Register
            </button>

            <div style="margin-top:15px; font-size:13px;">
                Already have an account?
                <a href="login.jsp" style="color:var(--lo-primary-light); font-weight:600;">Login</a>
            </div>

            <p style="color:red; margin-top:10px; font-size:13px;">${msg}</p>
        </form>
    </div>

</div>

<%@ include file="footer.jsp" %>
