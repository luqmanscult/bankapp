<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html><head><title>Transfer</title></head>
<body>
<h2>Transfer Funds</h2>
<c:if test="${not empty error}">
  <div style="color:red">${error}</div>
</c:if>
<form method="post" action="${pageContext.request.contextPath}/TransferServlet">
  To Account Number: <input name="toAccount" required /> <br/>
  Amount: <input name="amount" required /> <br/>
  <button type="submit">Send</button>
</form>
<p><a href="${pageContext.request.contextPath}/dashboard">Back</a></p>
</body></html>
