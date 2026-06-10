<%@ page import="model.Student,java.util.List,model.ChatHistory" contentType="text/html;charset=UTF-8" language="java" %>
<% Student student = (Student) session.getAttribute("student"); if (student == null) { response.sendRedirect("login.jsp"); return; } %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>AI Chatbot</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-primary"><div class="container"><a class="navbar-brand" href="dashboard.jsp">Student Dashboard</a></div></nav>
<div class="container py-4">
  <div class="row g-4">
    <div class="col-lg-7"><div class="card shadow-sm p-4"><h3>Ask Gemini</h3><form action="${pageContext.request.contextPath}/chat" method="post"><textarea class="form-control mb-3" name="message" rows="4" required></textarea><button class="btn btn-primary">Send</button></form><% if (request.getAttribute("response") != null) { %><div class="alert alert-info mt-3"><%= request.getAttribute("response") %></div><% } %></div></div>
    <div class="col-lg-5"><div class="card shadow-sm p-4"><h4>Recent History</h4><% List<ChatHistory> history = (List<ChatHistory>) request.getAttribute("history"); if (history != null) { for (ChatHistory item : history) { %><div class="border rounded p-2 mb-2"><strong>You:</strong> <%= item.getMessage() %><br><strong>AI:</strong> <%= item.getResponse() %></div><% } } else { %><p>No chat history yet.</p><% } %></div></div>
  </div>
</div>
</body>
</html>
