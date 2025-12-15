<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<%@ include file="header.jsp" %>

<!-- ============================================
🔵 LITTLE OAKS – REPORTS & ANALYTICS PAGE
Fully interactive: filters + charts + tables
============================================ -->
<style>
    .lo-report-page {
        max-width: 1200px;
        margin: 30px auto 40px;
        padding: 25px;
        border-radius: 24px;
        background: #ffffff;
        box-shadow: 0 8px 24px rgba(15, 23, 42, 0.08);
    }

    .lo-report-header {
        display: flex;
        justify-content: space-between;
        gap: 20px;
        align-items: center;
        margin-bottom: 25px;
    }

    .lo-report-title-block h1 {
        font-size: 26px;
        margin: 0 0 5px;
        color: #0f172a;
        font-weight: 700;
    }

    .lo-report-badge {
        font-size: 11px;
        text-transform: uppercase;
        letter-spacing: 0.08em;
        color: #0f766e;
        background: #ecfdf5;
        padding: 4px 10px;
        border-radius: 999px;
        display: inline-flex;
        align-items: center;
        gap: 6px;
        margin-bottom: 8px;
    }

    .lo-kpi-row {
        display: grid;
        grid-template-columns: repeat(5, 1fr);
        gap: 14px;
        margin: 20px 0 30px;
    }

    .lo-kpi-card {
        border-radius: 18px;
        padding: 15px;
        background: linear-gradient(135deg, #eff6ff, #ffffff);
        border: 1px solid rgba(148, 163, 184, 0.25);
    }

    .lo-kpi-label {
        font-size: 11px;
        text-transform: uppercase;
        color: #6b7280;
        letter-spacing: 0.08em;
    }

    .lo-kpi-value {
        font-size: 20px;
        font-weight: 700;
        color: #0f172a;
        margin-top: 6px;
    }

    .lo-report-grid {
        display: grid;
        grid-template-columns: 1fr 1fr;
        gap: 20px;
        margin-top: 15px;
    }

    .lo-report-card {
        border-radius: 18px;
        padding: 16px;
        background: #f8fafc;
        border: 1px solid rgba(148,163,184,0.25);
    }

    .lo-report-card h3 {
        margin: 0 0 6px;
        font-size: 15px;
        font-weight: 600;
    }

    .lo-report-canvas-wrapper {
        position: relative;
        width: 100%;
        min-height: 260px;
    }

    table.lo-table {
        width: 100%;
        border-collapse: collapse;
        font-size: 12px;
    }

    table.lo-table th {
        text-transform: uppercase;
        background: #e2e8f0;
        font-size: 11px;
        padding: 7px;
        color: #374151;
    }

    table.lo-table td {
        padding: 7px;
        border-bottom: 1px solid #e5e7eb;
    }

    .lo-pill-danger {
        padding: 2px 8px;
        background: #fef2f2;
        color: #991b1b;
        border-radius: 12px;
        font-size: 11px;
    }

    @media (max-width: 900px) {
        .lo-kpi-row { grid-template-columns: repeat(2, 1fr); }
        .lo-report-grid { grid-template-columns: 1fr; }
    }
</style>

<div class="lo-report-page">

    <!-- ========================
         HEADER
    ========================= -->
    <div class="lo-report-header">
        <div class="lo-report-title-block">
            <div class="lo-report-badge">📊 Analytics Overview</div>
            <h1>Little Oaks Performance Dashboard</h1>
            <p style="color:#64748b;">School-wide insights and reporting.</p>
        </div>
        <div style="font-size:12px; text-align:right; color:#6b7280;">
            <div>School: <strong>Little Oaks Primary School</strong></div>
            <div>Role: <strong>Administrator</strong></div>
        </div>
    </div>

    <!-- =========================
         FILTER BAR
    ========================= -->
    <div style="display:flex; justify-content:space-between; margin-bottom:18px; align-items:center;">
        <span style="color:#64748b; font-size:12px;"><strong>Filters:</strong> Select Term / Class / Subject</span>

        <div style="display:flex; gap:10px;">
            <!-- Term Filter -->
            <select id="termFilter" class="form-select" style="padding:6px 12px; border-radius:8px;">
                <option value="">All Terms</option>
                <option value="Term 1">Term 1</option>
                <option value="Term 2">Term 2</option>
                <option value="Term 3">Term 3</option>
            </select>

            <!-- Class Filter -->
            <select id="classFilter" class="form-select" style="padding:6px 12px; border-radius:8px;">
                <option value="">All Classes</option>
                <c:forEach var="c" items="${classList}">
                    <option value="${c.classId}">${c.className}</option>
                </c:forEach>
            </select>

            <!-- Subject Filter -->
            <select id="subjectFilter" class="form-select" style="padding:6px 12px; border-radius:8px;">
                <option value="">All Subjects</option>
                <c:forEach var="s" items="${subjectList}">
                    <option value="${s.subjectId}">${s.subjectName}</option>
                </c:forEach>
            </select>
        </div>
    </div>

    <!-- =========================
         KPI CARDS
    ========================= -->
    <div class="lo-kpi-row">
        <div class="lo-kpi-card">
            <div class="lo-kpi-label">Total Students</div>
            <div class="lo-kpi-value">${counts.totalStudents}</div>
        </div>

        <div class="lo-kpi-card">
            <div class="lo-kpi-label">Teachers</div>
            <div class="lo-kpi-value">${counts.totalTeachers}</div>
        </div>

        <div class="lo-kpi-card">
            <div class="lo-kpi-label">Classes</div>
            <div class="lo-kpi-value">${counts.totalClasses}</div>
        </div>

        <div class="lo-kpi-card">
            <div class="lo-kpi-label">Subjects</div>
            <div class="lo-kpi-value">${counts.totalSubjects}</div>
        </div>

        <div class="lo-kpi-card">
            <div class="lo-kpi-label">Overall Average</div>
            <div class="lo-kpi-value" id="overallAverageValue">
                <c:choose>
                    <c:when test="${not empty overallAverage}">
                        ${fn:substringBefore(overallAverage, '.')}%
                    </c:when>
                    <c:otherwise>N/A</c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <!-- =========================
         CHARTS ROW 1
    ========================= -->
    <div class="lo-report-grid">

        <!-- Pie Chart -->
        <div class="lo-report-card">
            <h3>Letter Grade Distribution</h3>
            <div class="lo-report-canvas-wrapper">
                <canvas id="letterChart"></canvas>
            </div>
        </div>

        <!-- Class Averages -->
        <div class="lo-report-card">
            <h3>Average by Class</h3>
            <div class="lo-report-canvas-wrapper">
                <canvas id="classChart"></canvas>
            </div>
        </div>
    </div>

    <!-- =========================
         TERM TREND
    ========================= -->
    <div class="lo-report-card" style="margin-top:20px;">
        <h3>Term Performance Trend</h3>
        <div class="lo-report-canvas-wrapper">
            <canvas id="termChart"></canvas>
        </div>
    </div>

    <!-- =========================
         TABLES
    ========================= -->
    <div class="lo-report-grid" style="margin-top:20px;">

        <!-- Top Students -->
        <div class="lo-report-card">
            <h3>Top Performing Learners</h3>

            <table class="lo-table">
                <thead>
                <tr>
                    <th>#</th>
                    <th>Student</th>
                    <th>Avg (%)</th>
                </tr>
                </thead>

                <tbody id="topStudentsBody">
                <c:forEach var="s" items="${topStudents}" varStatus="i">
                    <tr>
                        <td>${i.index + 1}</td>
                        <td>${s.studentName}</td>
                        <td><fmt:formatNumber value="${s.averageMark}" maxFractionDigits="1"/>%</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- At Risk -->
        <div class="lo-report-card">
            <h3>Learners at Risk</h3>

            <table class="lo-table">
                <thead>
                <tr>
                    <th>Student</th>
                    <th>Avg (%)</th>
                    <th>Status</th>
                </tr>
                </thead>

                <tbody id="atRiskBody">
                <c:forEach var="s" items="${atRiskStudents}">
                    <tr>
                        <td>${s.studentName}</td>
                        <td><fmt:formatNumber value="${s.averageMark}" maxFractionDigits="1"/>%</td>
                        <td><span class="lo-pill-danger">Monitor Closely</span></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>

    </div>
</div>

<!-- =========================
CHART.JS + FILTER LOGIC
========================= -->
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

<script>
    let letterChartInstance;
    let classChartInstance;
    let termChartInstance;

    /* --------------------------------------
       INITIAL CHART RENDERS (from JSP data)
       -------------------------------------- */

    function safe(arr) { return (arr && arr.length) ? arr : ["No data"]; }
    function safeNum(arr) { return (arr && arr.length) ? arr : [0]; }

    // ---- LETTER DATA ----
    const letterLabels = [
        <c:forEach var="ls" items="${letterStats}" varStatus="st">
        "${ls.letterGrade}"<c:if test="${!st.last}">,</c:if>
        </c:forEach>
    ];

    const letterValues = [
        <c:forEach var="ls" items="${letterStats}" varStatus="st">
        ${ls.count}<c:if test="${!st.last}">,</c:if>
        </c:forEach>
    ];

    // ---- CLASS DATA ----
    const classLabels = [
        <c:forEach var="c" items="${classAverages}" varStatus="st">
        "${c.className}"<c:if test="${!st.last}">,</c:if>
        </c:forEach>
    ];

    const classValues = [
        <c:forEach var="c" items="${classAverages}" varStatus="st">
        ${c.averageMark}<c:if test="${!st.last}">,</c:if>
        </c:forEach>
    ];

    // ---- TERM DATA ----
    const termLabels = [
        <c:forEach var="t" items="${termAverages}" varStatus="st">
        "${t.term}"<c:if test="${!st.last}">,</c:if>
        </c:forEach>
    ];

    const termValues = [
        <c:forEach var="t" items="${termAverages}" varStatus="st">
        ${t.averageMark}<c:if test="${!st.last}">,</c:if>
        </c:forEach>
    ];

    // ------------------------------------------------------
    // CREATE GRAPHS
    // ------------------------------------------------------
    document.addEventListener("DOMContentLoaded", () => {

        // Pie chart: Letters
        const Lctx = document.getElementById("letterChart");
        if (Lctx) {
            letterChartInstance = new Chart(Lctx, {
                type: 'pie',
                data: {
                    labels: safe(letterLabels),
                    datasets: [{
                        data: safeNum(letterValues),
                        backgroundColor: ['#1e3a8a','#2563eb','#3b82f6','#60a5fa','#93c5fd','#bfdbfe','#dbeafe']
                    }]
                },
                options: {
                    plugins: { legend: { position: "bottom" } }
                }
            });
        }

        // Bar chart: Class averages
        const Cctx = document.getElementById("classChart");
        if (Cctx) {
            classChartInstance = new Chart(Cctx, {
                type: 'bar',
                data: {
                    labels: safe(classLabels),
                    datasets: [{
                        label: 'Average (%)',
                        data: safeNum(classValues),
                        backgroundColor: '#3b82f6'
                    }]
                },
                options: {
                    scales: { y: { beginAtZero: true, max: 100 } },
                    plugins: { legend: { display: false } }
                }
            });
        }

        // Line chart: Terms
        const Tctx = document.getElementById("termChart");
        if (Tctx) {
            termChartInstance = new Chart(Tctx, {
                type: 'line',
                data: {
                    labels: safe(termLabels),
                    datasets: [{
                        label: "Term Avg (%)",
                        data: safeNum(termValues),
                        borderColor: "#10b981",
                        backgroundColor: "rgba(16,185,129,.15)",
                        tension: .3,
                        fill: true
                    }]
                },
                options: {
                    scales: { y: { beginAtZero: true, max: 100 } },
                    plugins: { legend: { display: false } }
                }
            });
        }
    });

    /* --------------------------------------
       FILTERS → AJAX → UPDATE EVERYTHING
       -------------------------------------- */

    const termFilter   = document.getElementById("termFilter");
    const classFilter  = document.getElementById("classFilter");
    const subjectFilter= document.getElementById("subjectFilter");

    [termFilter, classFilter, subjectFilter].forEach(el => {
        if (el) el.addEventListener("change", applyFilters);
    });

    function applyFilters() {
        const params = new URLSearchParams();
        params.append("action", "filter");
        if (termFilter.value) params.append("term", termFilter.value);
        if (classFilter.value) params.append("classId", classFilter.value);
        if (subjectFilter.value) params.append("subjectId", subjectFilter.value);

        fetch("ReportsController?" + params)
            .then(res => res.json())
            .then(updateDashboard)
            .catch(err => console.error(err));
    }

    function updateDashboard(data) {

        // KPI
        document.getElementById("overallAverageValue").textContent =
            data.overallAverage == null ? "N/A" : Math.round(data.overallAverage) + "%";

        // Update Pie Chart
        if (letterChartInstance) {
            letterChartInstance.data.labels = data.letterStats.map(x => x.letterGrade);
            letterChartInstance.data.datasets[0].data = data.letterStats.map(x => x.count);
            letterChartInstance.update();
        }

        // Update Class Chart
        if (classChartInstance) {
            classChartInstance.data.labels = data.classAverages.map(x => x.className);
            classChartInstance.data.datasets[0].data = data.classAverages.map(x => x.averageMark);
            classChartInstance.update();
        }

        // Update Term Chart
        if (termChartInstance) {
            termChartInstance.data.labels = data.termAverages.map(x => x.term);
            termChartInstance.data.datasets[0].data = data.termAverages.map(x => x.averageMark);
            termChartInstance.update();
        }

        // TOP STUDENTS TABLE
        const topBody = document.getElementById("topStudentsBody");
        topBody.innerHTML = data.topStudents.length
            ? data.topStudents.map((s, i) => `
            <tr>
                <td>${i + 1}</td>
                <td>${s.studentName}</td>
                <td>${s.averageMark.toFixed(1)}%</td>
            </tr>
        `).join("")
            : "<tr><td colspan='3'>No data</td></tr>";

        // AT RISK TABLE
        const riskBody = document.getElementById("atRiskBody");
        riskBody.innerHTML = data.atRiskStudents.length
            ? data.atRiskStudents.map(s => `
            <tr>
                <td>${s.studentName}</td>
                <td>${s.averageMark.toFixed(1)}%</td>
                <td><span class='lo-pill-danger'>Monitor Closely</span></td>
            </tr>
        `).join("")
            : "<tr><td colspan='3'>No data</td></tr>";
    }
</script>

<%@ include file="footer.jsp" %>
