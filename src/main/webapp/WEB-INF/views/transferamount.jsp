<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Transfer Amount</title>
<style>
    body {
        font-family: sans-serif;
        background: linear-gradient(135deg, #a8edea, #fed6e3);
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        min-height: 100vh;
    }

    form {
        background: #ffffff;
        padding: 30px 40px;
        border-radius: 15px;
        box-shadow: 0 6px 20px rgba(0,0,0,0.15);
        width: 350px;
        text-align: center;
    }

    form h1 {
        color: #333;
        margin-top: 0px;
        margin-bottom: 30px;
        font-size: 28px;
        text-shadow: 1px 1px 5px rgba(0,0,0,0.15);
    }

    label {
        display: block;
        margin-bottom: 6px;
        font-weight: 600;
        color: #333;
        font-size: 14px;
        text-align: left;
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
<%@ page session="true" %>

<%
    String accNo = (String) session.getAttribute("accountNumber");
%>



<form action="${pageContext.request.contextPath}/bank/customeraccount/transferedamount" method="post">

<h1>Transfer Amount</h1>

    <label>From Account Number:  </label>
    <input type="text" name="fromAccountNumber" value = <%= accNo %> readonly>

    <label>To Account Number: </label>
    <input type="text" name="toAccountNumber" required>

    <label>Amount: </label>
    <input type="number" name="amount" required>

    <input type="submit" value="Send">

</form>

</body>
</html>