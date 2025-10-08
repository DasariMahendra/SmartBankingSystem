<%@ page import="java.util.* ,com.model.*" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View loans</title>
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
<h2>View Loans</h2>

<%
    String accNo = (String) session.getAttribute("accountNumber");
%>

<table border="1">
<tr>
  <th>Accountant Name</th>
  <th>Account Number</th>
  <th>Loan Title</th>
  <th>Loan Amount</th>
  <th>Status</th>
</tr>

<%
List<Loan> loans = (List<Loan>) request.getAttribute("loans");
if (loans != null) {
    for (Loan loan : loans) {
%>
<tr>
  <td><%= loan.getAccount().getCustomer().getCustomerName() %></td>
  <td><%= loan.getAccount().getAccountNumber() %></td>
  <td><%= loan.getLoanTitle() %></td>
  <td><%= loan.getLoanAmount() %></td>
  <td><%= loan.getLoanStatus() %></td>
</tr>
<%
    }
}
%>

</table>
</body>

</html>