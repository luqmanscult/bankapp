<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Simple Bank - Home</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: linear-gradient(135deg, #0077b6, #00b4d8);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            color: #fff;
        }
        .card {
            border-radius: 1rem;
            box-shadow: 0 8px 20px rgba(0,0,0,0.3);
        }
        .btn-custom {
            background-color: #023e8a;
            border: none;
            border-radius: 50px;
            padding: 10px 20px;
            transition: 0.3s;
        }
        .btn-custom:hover {
            background-color: #03045e;
            transform: scale(1.05);
        }
        h1 {
            font-weight: bold;
        }
    </style>
</head>
<body>
<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6">
            <div class="card p-4 text-center bg-light text-dark">
                <h1 class="mb-3">💳 Simple Online Banking</h1>
                <p class="mb-4">Secure • Fast • Reliable</p>
                <div class="d-grid gap-3">
                    <a href="${pageContext.request.contextPath}/LoginServlet" class="btn btn-custom text-white">Login</a>
                    <a href="${pageContext.request.contextPath}/RegisterServlet" class="btn btn-outline-primary">Register</a>
                </div>
                <hr class="my-4">
                <p class="small text-muted mb-0">© 2025 Simple Bank | All rights reserved</p>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
