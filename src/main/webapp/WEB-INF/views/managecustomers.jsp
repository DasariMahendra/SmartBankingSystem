<%@ page import="java.util.* ,com.model.*" language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Customers</title>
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
    
    a.button-link {
    display: inline-block;
    padding: 6px 12px;
    background-color: #4CAF50;
    color: white;
    text-decoration: none;   /* remove underline */
    border-radius: 6px;
    transition: 0.3s ease;
	}
	
	a.button-link:hover {
	    background-color: #45a049;
	}
    
</style>
</head>
<body>
    <h2>All Customer Accounts</h2>
    <table border="1">
        <tr>
            <th>Customer Name</th>
            <th>Account Number</th>
            <th>Account Balance</th>
            <th>Action</th>
        </tr>

        <%
            List<Account> accounts = (List<Account>) request.getAttribute("accounts");
            if (accounts != null) {
                for (Account acc : accounts) {
        %>
        <tr>
            <td><%= acc.getCustomer().getCustomerName() %></td>
            <td><%= acc.getAccountNumber() %></td>
            <td><%= acc.getAccountBalance() %></td>
            <td>
                <a class="button-link" href="<%= request.getContextPath() %>/bank/admin/updateCustomerForm?accountId=<%= acc.getAccountNumber() %>">Update</a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>
</body>

</html>