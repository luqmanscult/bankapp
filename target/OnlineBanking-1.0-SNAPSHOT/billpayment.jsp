<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Bill Payment</title></head>
<body>
<h2>Pay Bills</h2>
<form action="billpay" method="post">
    <input type="hidden" name="accountId" value="${sessionScope.accountId}" />
    Bill Type:
    <select name="billType">
        <option value="Electricity">Electricity</option>
        <option value="Water">Water</option>
        <option value="Internet">Internet</option>
    </select><br/>
    Amount: <input type="number" step="0.01" name="amount" required /><br/>
    <button type="submit">Pay Bill</button>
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
