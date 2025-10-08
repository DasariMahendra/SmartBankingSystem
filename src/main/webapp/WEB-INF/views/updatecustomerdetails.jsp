<%@ page import="java.util.* ,com.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Details</title>
<style>
    body {
        font-family: sans-serif;
        background: linear-gradient(135deg, #a8edea, #fed6e3);
        margin: 0;
        padding: 0;
        display: flex;
        flex-direction: column;
        align-items: center;
        min-height: 100vh;
    }

    h1 {
        text-align: center;
        color: black;
        margin-top: 40px;
        text-shadow: 1px 1px 5px rgba(0,0,0,0.2);
    }

    form {
        background: #ffffff;
        margin-top: 25px;
        padding: 30px 40px;
        border-radius: 15px;
        box-shadow: 0 6px 20px rgba(0,0,0,0.15);
        width: 350px;
    }

    label {
        display: block;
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

<h1>Update Customer Bank Account Details</h1>

<%
    Account account = (Account) request.getAttribute("account");
%>

<form action="<%= request.getContextPath() %>/bank/admin/updatedcustomerdetails" method="post">

    <input type="hidden" name="accountId" value="<%= account.getAccountNumber() %>" />
    
    <label>Customer Name: </label>
    <input type="text" name="customerName" value="<%= account.getCustomer().getCustomerName() %>" required>

    <label>Customer Age: </label>
    <input type="number" name="customerAge" value="<%= account.getCustomer().getCustomerAge() %>">

    <label>Customer Email: </label>
    <input type="email" name="customerEmail" value="<%= account.getCustomer().getCustomerEmail() %>" required>

    <label>Customer Phone Number: </label>
    <input type="number" name="customerPhoneNumber" value="<%= account.getCustomer().getCustomerPhoneNumber() %>" required>

    <input type="submit" value="Update">

</form>
</body>

</html>