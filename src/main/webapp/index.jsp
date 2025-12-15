<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Little Oaks Primary School</title>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="css/main.css">
</head>
<body>

<!-- NAVBAR -->
<header class="lo-navbar">
    <div class="lo-brand">
        <div class="lo-brand-logo">
            <!-- Tree mascot face 😊🌳 (placeholder emoji combo) -->
            🌳
        </div>
        <div class="lo-brand-text">
            <span>Little Oaks</span>
            <span>Small learners, strong roots.</span>
        </div>
    </div>

    <ul class="lo-nav-links">
        <li><a href="#home">Home</a></li>
        <li><a href="#about">About</a></li>
        <li><a href="#teachers">Teachers</a></li>
        <li><a href="#contact">Contact</a></li>
    </ul>

    <div class="lo-nav-cta">
        <button class="lo-btn lo-btn-outline" onclick="location.href='login.jsp'">Login</button>
        <button class="lo-btn lo-btn-primary" onclick="location.href='register.jsp'">Enroll Now</button>
    </div>
</header>

<!-- HERO SECTION -->
<main id="home" style="position:relative; overflow:hidden;">
    <div class="lo-hero-blob"></div>

    <section class="lo-hero">
        <div class="lo-hero-left">
            <div class="lo-hero-badge">
                <span>🏫 Little Oaks Primary School</span>
            </div>

            <h1 class="lo-hero-title">
                Welcome to<br>
                <span class="lo-hero-title-highlight">Little Oaks</span>
            </h1>
            <h2 class="lo-hero-subtitle">Small learners, strong roots.</h2>

            <p class="lo-hero-text">
                A warm and nurturing environment where curiosity grows, confidence blossoms,
                and every child is supported to reach their full potential.
            </p>

            <div class="lo-hero-cta-row">
                <button class="lo-btn lo-btn-primary" onclick="location.href='register.jsp'">
                    Contact & Enroll →
                </button>
                <button class="lo-btn lo-btn-outline" onclick="location.href='login.jsp'">
                    Parent / Staff Login
                </button>
            </div>
        </div>

        <div class="lo-hero-right">
            <div class="lo-hero-illustration-card">
                <!-- TODO: put your kids illustration image here -->
                <!-- Example path: webapp/images/little-oaks-kids.png -->
                <img src="images/kids-hero.png" alt="Smiling children walking to school">
            </div>
        </div>
    </section>

    <!-- Feature strip / highlights -->
    <section class="lo-feature-strip" id="about">
        <div class="lo-feature-card">
            <div class="lo-feature-icon">📚</div>
            <div class="lo-feature-title">Strong Foundations</div>
            <div class="lo-feature-text">
                Carefully designed lessons build core literacy, numeracy and life skills.
            </div>
        </div>
        <div class="lo-feature-card">
            <div class="lo-feature-icon">🌿</div>
            <div class="lo-feature-title">Nurturing Environment</div>
            <div class="lo-feature-text">
                Small classes, caring teachers and safe spaces for every learner.
            </div>
        </div>
        <div class="lo-feature-card" id="teachers">
            <div class="lo-feature-icon">👩‍🏫</div>
            <div class="lo-feature-title">Dedicated Teachers</div>
            <div class="lo-feature-text">
                Passionate staff focused on growing confident, creative children.
            </div>
        </div>
        <div class="lo-feature-card" id="contact">
            <div class="lo-feature-icon">📞</div>
            <div class="lo-feature-title">Stay Connected</div>
            <div class="lo-feature-text">
                Parents stay informed with our online portal for updates, grades and messages.
            </div>
        </div>
    </section>
</main>

<footer class="lo-footer">
    © 2025 Little Oaks Primary School · Small learners, strong roots.
</footer>

</body>
</html>
