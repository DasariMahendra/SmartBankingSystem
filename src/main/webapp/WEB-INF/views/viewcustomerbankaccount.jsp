<%@ page import="java.util.* ,com.model.*" language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Account</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background: linear-gradient(135deg, #e0c3fc, #8ec5fc);
        margin: 0;
        padding: 0;
    }

    h2 {
        text-align: center;
        margin-top: 20px;
        color: #333;
    }

    table {
        width: 90%;
        margin: 30px auto;
        border-collapse: collapse;
        background: white;
        border-radius: 10px;
        overflow: hidden;
        box-shadow: 0 4px 15px rgba(0,0,0,0.2);
    }

    th, td {
        padding: 12px 15px;
        text-align: center;
    }

    th {
        background-color: #4CAF50;
        color: white;
        font-weight: bold;
        text-transform: uppercase;
        letter-spacing: 1px;
    }

    tr:nth-child(even) {
        background-color: #f9f9f9;
    }

    tr:hover {
        background-color: #f1f7ff;
        transition: 0.3s ease;
    }

    select {
        padding: 6px;
        border-radius: 6px;
        border: 1px solid #ccc;
        background: #fdfdfd;
        cursor: pointer;
    }

    input[type="submit"] {
        padding: 6px 12px;
        border: none;
        border-radius: 6px;
        background-color: #4CAF50;
        color: white;
        cursor: pointer;
        transition: 0.3s ease;
    }

    input[type="submit"]:hover {
        background-color: #45a049;
    }

    form {
        display: flex;
        gap: 5px;
        justify-content: center;
        align-items: center;
    }
</style>
</head>
<body>

<%
    Account account = (Account) request.getAttribute("account");
%>

<h2>Welcome  <%= account.getCustomer().getCustomerName() %></h2>


<table border="1">
<tr>
<th>Accountant Name</th>
<th>Accountant Email</th>
<th>Accountant Phone Number</th>
<th>Account Number</th>
<th>Account Balance</th>
</tr>


<tr>
<td><%= account.getCustomer().getCustomerName() %></td>
<td><%= account.getCustomer().getCustomerEmail() %></td>
<td><%= account.getCustomer().getCustomerPhoneNumber() %></td>
<td><%= account.getAccountNumber() %></td>
<td><%= account.getAccountBalance() %></td>
</tr>


</table>
</body>
</html>