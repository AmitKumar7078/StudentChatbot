<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Assistant Chatbot</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
  <div class="container">
    <a class="navbar-brand" href="${pageContext.request.contextPath}/">Student Assistant Chatbot</a>
    <div class="d-flex gap-2">
      <a class="btn btn-outline-light" href="${pageContext.request.contextPath}/jsp/register.jsp">Register</a>
      <a class="btn btn-light" href="${pageContext.request.contextPath}/jsp/login.jsp">Login</a>
    </div>
  </div>
</nav>
<main class="container py-5">
  <div class="row align-items-center g-5">
    <div class="col-lg-7">
      <h1 class="display-5 fw-bold">AI-powered support for students</h1>
      <p class="lead">Chat with Gemini, manage notes, prepare for placements, and analyze resumes in one platform.</p>
      <a class="btn btn-primary btn-lg" href="${pageContext.request.contextPath}/jsp/register.jsp">Get Started</a>
    </div>
    <div class="col-lg-5"><div class="card shadow-sm p-4"><h3>Features</h3><ul class="mb-0"><li>Student authentication</li><li>Gemini AI chatbot</li><li>Notes upload & search</li><li>Placement question generation</li><li>Resume analyzer</li></ul></div></div>
  </div>
</main>
</body>
</html>
