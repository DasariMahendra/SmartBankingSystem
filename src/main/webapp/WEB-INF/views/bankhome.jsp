<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bank</title>
<style>
    body {
        font-family: sans-serif;
        background: linear-gradient(135deg, #a8edea, #fed6e3);
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .container {
        background-color: #fff;
        padding: 40px;
        border-radius: 12px;
        box-shadow: 0px 4px 15px rgba(0,0,0,0.15);
        text-align: center;
        width: 350px;
    }

    .container h1 {
        color: green;
        margin-top: 0px;
        margin-bottom: 25px;
        display: flex;
        align-items: center;
        justify-content: center;
    }

    .link-btn {
        display: block;
        background-color: rgb(133, 241, 133);
        color: black;
        text-decoration: none;
        font-size: 20px;
        font-weight: bold;
        padding: 12px;
        margin: 12px 0;
        border-radius: 6px;
        transition: all 0.3s ease;
    }

    .link-btn:hover {
        background-color: rgb(21, 235, 21);
        transform: scale(1.05);
    }
</style>
</head>
<body>
	<div class="container">
    	<h1> Smart Bank System </h1>
        <a class="link-btn" href="${pageContext.request.contextPath}/bank/admin/login">Bank Admin</a>
        <a class="link-btn" href="${pageContext.request.contextPath}/bank/customer/login">Bank Customer</a>
    </div>
</body>
</html>
