<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Placement Preparation</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary"><div class="container"><a class="navbar-brand" href="dashboard.jsp">Dashboard</a></div></nav>
<div class="container py-4">
  <h3>Generate Placement Questions</h3>
  <form action="${pageContext.request.contextPath}/placement" method="post" class="card p-4 shadow-sm mb-4">
    <select class="form-select mb-3" name="category">
      <option>Aptitude</option><option>Reasoning</option><option>Verbal</option><option>Arrays</option><option>Strings</option><option>Linked List</option><option>Stack</option><option>Queue</option><option>Tree</option><option>Graph</option>
    </select>
    <button class="btn btn-primary">Generate</button>
  </form>
  <% if (request.getAttribute("placementResult") != null) { %>
  <div class="card p-4 shadow-sm"><pre class="mb-0"><%= request.getAttribute("placementResult") %></pre></div>
  <% } %>
</div>
</body>
</html>
