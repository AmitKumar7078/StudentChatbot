<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Registration</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="bg-light">
<div class="container py-5">
  <div class="row justify-content-center">
    <div class="col-md-6">
      <div class="card shadow-sm p-4">
        <h3 class="mb-3">Register</h3>
        <% if (request.getAttribute("error") != null) { %><div class="alert alert-danger"><%= request.getAttribute("error") %></div><% } %>
        <form action="${pageContext.request.contextPath}/register" method="post">
          <input class="form-control mb-3" type="text" name="name" placeholder="Full Name" required>
          <input class="form-control mb-3" type="email" name="email" placeholder="Email" required>
          <input class="form-control mb-3" type="password" name="password" placeholder="Password" required>
          <input class="form-control mb-3" type="text" name="branch" placeholder="Branch" required>
          <input class="form-control mb-3" type="number" name="year" placeholder="Year" required>
          <button class="btn btn-primary w-100">Register</button>
        </form>
        <p class="mt-3 text-center"><a href="login.jsp">Already have an account?</a></p>
      </div>
    </div>
  </div>
</div>
</body>
</html>
