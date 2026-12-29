
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Administrator Login</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            font-family: Arial, sans-serif;
            background: #101827;
            color: #ffffff;
        }

        .login-box {
            width: 90%;
            max-width: 420px;
            padding: 40px;
            background: #1e293b;
            border-radius: 16px;
            box-shadow: 0 15px 40px rgba(0,0,0,0.3);
        }

        h2 {
            margin-bottom: 8px;
        }

        p {
            color: #aab6c8;
        }

        input {
            width: 100%;
            padding: 13px;
            margin: 10px 0 18px;
            border: 1px solid #475569;
            border-radius: 8px;
            background: #0f172a;
            color: white;
        }

        button {
            width: 100%;
            padding: 14px;
            border: none;
            border-radius: 8px;
            background: #3b82f6;
            color: white;
            font-size: 16px;
            cursor: pointer;
        }

        button:hover {
            background: #2563eb;
        }

        .error {
            color: #ff8585;
            margin-bottom: 15px;
        }

        a {
            display: block;
            margin-top: 20px;
            text-align: center;
            color: #93c5fd;
            text-decoration: none;
        }
    </style>
</head>

<body>

    <div class="login-box">

        <h2>Administrator Login</h2>
        <p>Access the event management dashboard.</p>

        <%
    String errorMessage =
        (String) request.getAttribute("errorMessage");

    if (errorMessage != null) {
        errorMessage = errorMessage.replace("&", "&amp;")
                                   .replace("<", "&lt;")
                                   .replace(">", "&gt;")
                                   .replace("\"", "&quot;")
                                   .replace("'", "&#39;");
%>

<div class="error">
    <%= errorMessage %>
</div>

<%
    }
%>
        <form action="${pageContext.request.contextPath}/AdminLoginServlet"
              method="post">

            <label>Admin Username</label>
            <input type="text" name="username"
                   autocomplete="username" required>

            <label>Password</label>
            <input type="password" name="password"
                   autocomplete="current-password" required>

            <button type="submit">Login as Admin</button>

        </form>

        <a href="${pageContext.request.contextPath}/index.jsp">
            Back to Home
        </a>

    </div>

</body>
</html>
