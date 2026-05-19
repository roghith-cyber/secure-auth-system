<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.auth.model.User" %>
<%
    User loggedUser = (User) session.getAttribute("loggedUser");
    if (loggedUser == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container" style="width: 500px;">
        <h2>Dashboard</h2>
        <h3>Welcome, <%= loggedUser.getName() %>!</h3>
        <p>Email: <%= loggedUser.getEmail() %></p>
        <p class="success">Your account is fully verified and secure.</p>
        <br>
        <a href="logout">
            <button style="background-color: #d9534f;">Logout</button>
        </a>
    </div>
</body>
</html>
