<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    if (session.getAttribute("registeredEmail") == null) {
        response.sendRedirect("register.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Verify OTP</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h2>Email Verification</h2>
        <p>We've sent a 6-digit OTP to your email: <b><%= session.getAttribute("registeredEmail") %></b></p>
        <% if(request.getAttribute("errorMessage") != null) { %>
            <p class="msg"><%= request.getAttribute("errorMessage") %></p>
        <% } %>
        <form action="verify" method="post">
            <input type="text" name="otp" placeholder="Enter OTP" required pattern="[0-9]{6}">
            <button type="submit">Verify</button>
        </form>
    </div>
</body>
</html>
