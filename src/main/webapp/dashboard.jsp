<%@ page import="java.sql.*, com.bankapp.util.ConnectionPool" %>
<%@ page session="true" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");
    String fullName = (String) session.getAttribute("fullName");
    String username = (String) session.getAttribute("username");

    if (userId == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    String accountNumber = "";
    double balance = 0.0;
    String accountType = "";
    String createdAt = "";
    int accountId = 0;

    ConnectionPool pool = ConnectionPool.getInstance();
    Connection conn = null;

    try {
        conn = pool.getConnection();
        String sql = "SELECT account_id, account_number, balance, account_type, created_at FROM accounts WHERE user_id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, userId);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            accountId = rs.getInt("account_id");
            accountNumber = rs.getString("account_number");
            balance = rs.getDouble("balance");
            accountType = rs.getString("account_type");
            createdAt = rs.getString("created_at");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    } finally {
        pool.freeConnection(conn);
    }

    // Check for success/error messages
    String message = "";
    String msgType = "";
    if ("transfer".equals(request.getParameter("success"))) {
        message = "? Transfer successful!";
        msgType = "success";
    } else if ("error".equals(request.getParameter("error"))) {
        message = "? Transfer failed!";
        msgType = "error";
    }
%>

<!DOCTYPE html>
<html>
<head>
  <title>Dashboard</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: linear-gradient(135deg, #0072ff, #00c6ff);
      color: #333;
      text-align: center;
      padding: 50px;
    }
    .dashboard {
      background: white;
      width: 450px;
      margin: auto;
      border-radius: 15px;
      box-shadow: 0 4px 20px rgba(0,0,0,0.2);
      padding: 30px;
    }
    h2 {
      color: #0072ff;
    }
    .info {
      text-align: left;
      margin-top: 20px;
    }
    .info p {
      margin: 8px 0;
      font-size: 16px;
    }
    form {
      margin-top: 30px;
      text-align: left;
    }
    input, select {
      width: 90%;
      padding: 10px;
      margin: 8px 0;
      border: 1px solid #ccc;
      border-radius: 8px;
    }
    button {
      background-color: #0072ff;
      color: white;
      padding: 10px 20px;
      border: none;
      border-radius: 8px;
      cursor: pointer;
      margin-top: 10px;
      width: 95%;
    }
    button:hover {
      background-color: #005fcc;
    }
    .logout {
      background-color: #ff4d4d;
      margin-top: 15px;
    }
    .message {
      margin-top: 15px;
      padding: 10px;
      border-radius: 8px;
    }
    .success {
      background-color: #d4edda;
      color: #155724;
    }
    .error {
      background-color: #f8d7da;
      color: #721c24;
    }
  </style>
</head>
<body>
  <div class="dashboard">
    <h2>Welcome, <%= fullName %>!</h2>

    <% if (!message.isEmpty()) { %>
        <div class="message <%= msgType %>"><%= message %></div>
    <% } %>

    <div class="info">
      <p><strong>Username:</strong> <%= username %></p>
      <p><strong>Account Number:</strong> <%= accountNumber %></p>
      <p><strong>Balance:</strong> $<%= balance %></p>
      <p><strong>Account Type:</strong> <%= accountType %></p>
      <p><strong>Created On:</strong> <%= createdAt %></p>
    </div>

    <hr/>
    <h3>Transfer Money</h3>
    <form action="TransferServlet" method="post">
        <input type="hidden" name="account_from" value="<%= accountId %>" />

        <label>Recipient Type:</label>
        <select name="recipient_type" id="recipient_type" required>
            <option value="internal">Internal Account</option>
            <option value="external">Phone Number</option>
        </select><br/>

        <input type="text" name="recipient" id="recipient" placeholder="Recipient Account Number" required /><br/>
        <input type="number" step="0.01" name="amount" placeholder="Amount" required /><br/>
        <input type="text" name="description" placeholder="Description (optional)" /><br/>
        <button type="submit">Send Money</button>
    </form>

    <form action="LogoutServlet" method="get">
        <button class="logout">Logout</button>
    </form>
  </div>

  <script>
    const recipientType = document.getElementById('recipient_type');
    const recipientInput = document.getElementById('recipient');

    recipientType.addEventListener('change', () => {
        if(recipientType.value === 'internal') {
            recipientInput.placeholder = 'Recipient Account Number';
        } else {
            recipientInput.placeholder = 'Phone Number';
        }
    });
  </script>
</body>
</html>
