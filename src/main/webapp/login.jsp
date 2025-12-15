<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="header.jsp" %>

<div class="lo-content" style="display:flex; justify-content:center; align-items:center; min-height:70vh;">

    <div class="lo-form-card">
        <h2 class="lo-form-title">Welcome Back 🌳</h2>

        <form action="auth" method="post">
            <input type="hidden" name="action" value="login">

            <div class="lo-form-group">
                <label>Username</label>
                <input type="text" name="username" class="lo-input" placeholder="Enter your username" required>
            </div>

            <div class="lo-form-group">
                <label>Password</label>
                <input type="password" name="password" class="lo-input" placeholder="Enter your password" required>
            </div>

            <button type="submit" class="lo-btn lo-btn-primary" style="width:100%; margin-top:10px;">
                Login
            </button>

            <div style="margin-top:15px; font-size:13px;">
                Don’t have an account?
                <a href="register.jsp" style="color:var(--lo-primary-light); font-weight:600;">Register</a>
            </div>

            <p style="color:red; margin-top:10px; font-size:13px;">${msg}</p>
        </form>
    </div>

</div>

<%@ include file="footer.jsp" %>
