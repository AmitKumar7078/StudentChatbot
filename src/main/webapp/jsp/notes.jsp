<%@ page import="java.util.List,model.Note" contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Notes Module</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary"><div class="container"><a class="navbar-brand" href="dashboard.jsp">Dashboard</a></div></nav>
<div class="container py-4">
  <h3>Upload Notes</h3>
  <form action="${pageContext.request.contextPath}/upload-notes" method="post" enctype="multipart/form-data" class="card p-4 shadow-sm mb-4">
    <input class="form-control mb-2" type="text" name="subject" placeholder="Subject" required>
    <input class="form-control mb-2" type="text" name="title" placeholder="Title" required>
    <textarea class="form-control mb-2" name="description" placeholder="Description"></textarea>
    <input class="form-control mb-2" type="file" name="file" required>
    <button class="btn btn-primary">Upload</button>
  </form>

  <h4>Search Notes</h4>
  <form class="mb-3" method="get" action="${pageContext.request.contextPath}/notes">
    <input class="form-control" type="text" name="keyword" placeholder="Search by subject, title or description">
  </form>
  <% List<Note> notes = (List<Note>) request.getAttribute("notes"); if (notes != null) { for (Note n : notes) { %>
    <div class="card p-3 mb-3 shadow-sm">
      <h5><%= n.getTitle() %></h5>
      <p class="mb-1"><strong>Subject:</strong> <%= n.getSubject() %></p>
      <p class="mb-1"><%= n.getDescription() %></p>
      <a class="btn btn-sm btn-outline-primary" href="<%= request.getContextPath() %>/<%= n.getFilePath() %>" target="_blank">Download</a>
      <a class="btn btn-sm btn-danger" href="${pageContext.request.contextPath}/delete-notes?id=<%= n.getId() %>">Delete</a>
    </div>
  <% } } %>
</div>
</body>
</html>
