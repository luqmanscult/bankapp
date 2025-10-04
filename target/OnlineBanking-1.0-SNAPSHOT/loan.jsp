<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Loan Request</title></head>
<body>
<h2>Request Loan</h2>
<form action="loan" method="post">
    <input type="hidden" name="userId" value="${sessionScope.userId}" />
    Amount: <input type="number" step="0.01" name="amount" required /><br/>
    <button type="submit">Request Loan</button>
</form>

<c:if test="${not empty message}">
    <p style="color:green">${message}</p>
</c:if>
<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>
<a href="dashboard.jsp">Back to Dashboard</a>
</body>
</html>
