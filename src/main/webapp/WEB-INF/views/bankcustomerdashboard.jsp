<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bank Customer Dashboard</title>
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
        padding: 30px 40px;
        border-radius: 12px;
        box-shadow: 0px 4px 15px rgba(0,0,0,0.15);
        text-align: center;
        width: 400px; /* uniform width */
    }

    .container h1 {
        color: #0c030b;
        margin: 0 0 25px 0;
        padding: 0px;
        border-radius: 8px;
        width: 100%;
        box-sizing: border-box;
        text-align: center;
        font-size: 30px;
        white-space: nowrap; 
        overflow: hidden;
    }

    .link-btn {
        display: block;
        background-color: #de8ccd;
        color: rgb(16, 3, 3);
        text-decoration: none;
        font-size: 16px;
        font-weight: bold;
        padding: 14px;
        margin: 10px 0;
        border-radius: 6px;
        transition: all 0.3s ease;
        width: 100%;
        box-sizing: border-box;
        text-align: center;
    }

    .link-btn:hover {
        background-color: #9d209d;
        color: #fff;
        transform: scale(1.02);
    }
</style>
</head>
<body>
	<div class="container">
    	<h1>Bank Customer Dashboard</h1>
        <a class="link-btn" href="${pageContext.request.contextPath}/bank/customeraccount/viewbankaccount">View Account</a>
        <a class="link-btn" href="${pageContext.request.contextPath}/bank/customeraccount/addbalance">Add Amount</a>
        <a class="link-btn" href="${pageContext.request.contextPath}/bank/customeraccount/transferaccount">Transfer Amount</a>
        <a class="link-btn" href="${pageContext.request.contextPath}/bank/customeraccount/loanrequest">Apply Loan</a>
        <a class="link-btn" href="${pageContext.request.contextPath}/bank/customeraccount/loanupdate">View Loans</a>
    </div>
</body>
</html>
