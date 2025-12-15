<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ include file="header.jsp" %>

<div class="container p-5">
    <h2 class="text-center mb-4">👨‍👩‍👧 My Children</h2>

    <c:if test="${empty children}">
        <p class="text-center text-muted">No linked student records found.</p>
    </c:if>

    <div class="row">
        <c:forEach var="st" items="${children}">
            <div class="col-md-4">
                <div class="card shadow-sm mb-3 p-3">
                    <h5>${st.name} ${st.surname}</h5>
                    <p>Class ID: ${st.classId}</p>
                    <button class="btn btn-primary"
                            onclick="location.href='ParentController?action=report&studentId=${st.studentId}'">
                        📘 View Report
                    </button>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<%@ include file="footer.jsp" %>
