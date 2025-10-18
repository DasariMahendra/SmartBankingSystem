<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Bank Admin SignUp</title>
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
        background: #fff;
        padding: 35px 40px;
        border-radius: 12px;
        box-shadow: 0 4px 15px rgba(0,0,0,0.2);
        text-align: center;
        width: 350px;
    }

    .form-container h1 {
        margin-top: 0;
        margin-bottom: 25px;
        color: #333;
        text-shadow: 1px 1px 3px rgba(0,0,0,0.1);
    }

    label {
        display: block;
        text-align: left;
        font-weight: bold;
        color: #444;
        margin-bottom: 6px;
    }

    input[type="email"],
    input[type="password"] {
        width: 100%;
        padding: 10px;
        border: 1px solid #ccc;
        border-radius: 6px;
        margin-bottom: 20px;
        transition: 0.3s;
        font-size: 15px;
        box-sizing: border-box;
    }

    input[type="email"]:focus,
    input[type="password"]:focus {
        border-color: #66a6ff;
        outline: none;
        box-shadow: 0 0 8px rgba(102,166,255,0.4);
    }

    input[type="submit"] {
        width: 100%;
        padding: 12px;
        background-color: #4CAF50;
        color: #fff;
        font-size: 16px;
        font-weight: bold;
        border: none;
        border-radius: 6px;
        cursor: pointer;
        transition: 0.3s;
    }

    input[type="submit"]:hover {
        background-color: #45a049;
        transform: scale(1.05);
    }

    p {
        margin-top: 15px;
        font-size: 14px;
    }

    p a {
        color: #4CAF50;
        font-weight: bold;
        text-decoration: none;
    }

    p a:hover {
        text-decoration: underline;
    }
</style>
</head>
<body>

<div class="form-container">
    <h1>Admin Signup</h1>

    <form action="${pageContext.request.contextPath}/bank/admin/adminsignup" method="post">

        <label>Email:</label>
        <input type="email" name="adminEmail" placeholder="Enter email" required>

        <label>Password:</label>
        <input type="password" name="adminPassword" placeholder="Enter password" required>
   
		<label>Confirm Password: </label>
		<input type="password" name="confirm-password" placeholder="Enter confirm password" required>
		
		<input type="submit" value="SignUp">
		
		</form>
		<p> Are you a Existing User? 
			<a href="${pageContext.request.contextPath}/bank/admin/login">Login</a>
		</p>
</div>
</body>
</html>