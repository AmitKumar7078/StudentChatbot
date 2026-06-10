<%@ page import="model.Student" contentType="text/html;charset=UTF-8" language="java" %>
<% Student student = (Student) session.getAttribute("student"); if (student == null) { response.sendRedirect("login.jsp"); return; } %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary"><div class="container"><a class="navbar-brand" href="#">Student Dashboard</a><div class="d-flex gap-2"><a class="btn btn-outline-light" href="${pageContext.request.contextPath}/logout">Logout</a></div></div></nav>
<div class="container py-4">
  <h2>Welcome, <%= student.getName() %></h2>
  <p class="text-muted">Branch: <%= student.getBranch() %> | Year: <%= student.getYear() %></p>
  <div class="row g-4 mt-2">
    <div class="col-md-4"><a class="card text-decoration-none text-dark p-3 shadow-sm" href="chat.jsp"><h4>AI Chatbot</h4><p>Ask Gemini for academic support.</p></a></div>
    <div class="col-md-4"><a class="card text-decoration-none text-dark p-3 shadow-sm" href="notes.jsp"><h4>Notes</h4><p>Upload, search and download notes.</p></a></div>
    <div class="col-md-4"><a class="card text-decoration-none text-dark p-3 shadow-sm" href="placement.jsp"><h4>Placement Prep</h4><p>Generate aptitude and DSA questions.</p></a></div>
    <div class="col-md-4"><a class="card text-decoration-none text-dark p-3 shadow-sm" href="resume.jsp"><h4>Resume Analyzer</h4><p>Get ATS score and suggestions.</p></a></div>
  </div>
</div>
</body>
</html>
