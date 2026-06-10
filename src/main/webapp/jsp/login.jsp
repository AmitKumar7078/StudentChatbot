<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="bg-light">
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-md-5">
      <div class="card shadow-sm p-4">
        <h3 class="mb-3">Login</h3>
        <% if (request.getAttribute("error") != null) { %><div class="alert alert-danger"><%= request.getAttribute("error") %></div><% } %>
        <% if (request.getAttribute("message") != null) { %><div class="alert alert-success"><%= request.getAttribute("message") %></div><% } %>
        <form action="${pageContext.request.contextPath}/login" method="post">
          <input class="form-control mb-3" type="email" name="email" placeholder="Email" required>
          <input class="form-control mb-3" type="password" name="password" placeholder="Password" required>
          <button class="btn btn-primary w-100">Login</button>
        </form>
        <p class="mt-3 text-center"><a href="register.jsp">Create account</a></p>
        <p class="text-center"><a href="admin-login.jsp">Admin Login</a></p>
      </div>
    </div>
  </div>
</div>
</body>
</html>
