<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Bank Account</title>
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

    .form-container {
        background: #ffffff;
        padding: 30px 40px;
        border-radius: 15px;
        box-shadow: 0 6px 20px rgba(0,0,0,0.15);
        width: 420px;  
        text-align: center;
    }

    .form-container h1 {
        width: 100%;   
        display: block;
        margin-top: 0;
        margin-bottom: 25px;
        padding: 10px;
        border-radius: 8px;
        color: #333;
        text-shadow: 1px 1px 4px rgba(0,0,0,0.1);
    }

    label {
        display: block;
        text-align: left;
        margin-bottom: 6px;
        font-weight: 600;
        color: #333;
        font-size: 14px;
    }

    input[type="text"],
    input[type="number"],
    input[type="email"] {
        width: 100%;
        padding: 12px;
        margin-bottom: 18px;
        border-radius: 8px;
        border: 1px solid #ccc;
        font-size: 15px;
        transition: 0.3s;
        box-sizing: border-box;
    }

    input[type="text"]:focus,
    input[type="number"]:focus,
    input[type="email"]:focus {
        border-color: #66a6ff;
        outline: none;
        box-shadow: 0 0 6px rgba(102, 166, 255, 0.5);
    }

    input[type="submit"] {
        width: 100%;
        padding: 12px;
        border-radius: 8px;
        border: none;
        background-color: #66a6ff;
        color: white;
        font-size: 16px;
        font-weight: 600;
        cursor: pointer;
        transition: 0.3s;
    }

    input[type="submit"]:hover {
        background-color: #4d8efc;
        transform: scale(1.03);
    }
</style>
</head>
<body>

<div class="form-container">
    <h1>Customer Bank Account Details</h1>

    <form action="${pageContext.request.contextPath}/bank/admin/createdbankaccount" method="post">

        <label>Customer Name:</label>
        <input type="text" name="name" required>

        <label>Customer Age:</label>
        <input type="number" name="age">

        <label>Customer Email:</label>
        <input type="email" name="email" required>

        <label>Customer Phone Number:</label>
        <input type="number" name="phoneNumber" required>

        <input type="submit" value="Create Account">
    </form>
</div>

</body>
</html>
