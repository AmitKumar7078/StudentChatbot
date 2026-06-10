<%@ page import="java.util.List,model.Student" contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-4">
  <h2>Admin Dashboard</h2>
  <p class="text-muted">View students, delete accounts, upload notes and review chat stats.</p>
  <div class="row g-4 mb-4">
    <div class="col-md-4"><div class="card p-3 shadow-sm"><h5>Students</h5><p>Manage student accounts.</p></div></div>
    <div class="col-md-4"><div class="card p-3 shadow-sm"><h5>Notes</h5><p>Upload academic resources.</p></div></div>
    <div class="col-md-4"><div class="card p-3 shadow-sm"><h5>Chat Stats</h5><p>View history and analytics.</p></div></div>
  </div>
  <div class="card shadow-sm p-4">
    <h4>Registered Students</h4>
    <% List<Student> students = (List<Student>) request.getAttribute("students"); if (students != null) { %>
    <table class="table table-striped">
      <thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Branch</th><th>Year</th><th>Action</th></tr></thead>
      <tbody>
      <% for (Student s : students) { %>
      <tr><td><%= s.getId() %></td><td><%= s.getName() %></td><td><%= s.getEmail() %></td><td><%= s.getBranch() %></td><td><%= s.getYear() %></td><td><a class="btn btn-sm btn-danger" href="${pageContext.request.contextPath}/delete-student?id=<%= s.getId() %>">Delete</a></td></tr>
      <% } %>
      </tbody>
    </table>
    <% } %>
  </div>
</div>
</body>
</html>
