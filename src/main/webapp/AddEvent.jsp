
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    if (session == null ||
        !"ADMIN".equals(session.getAttribute("adminRole"))) {

        response.sendRedirect(
            request.getContextPath() + "/AdminLogin.jsp"
        );
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Add New Event</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }

        .container {
            background: white;
            width: 90%;
            max-width: 450px;
            padding: 35px;
            border-radius: 14px;
            box-shadow: 0 5px 25px rgba(0,0,0,0.08);
        }

        h2 {
            color: #1e293b;
            margin-top: 0;
        }

        label {
            display: block;
            margin: 18px 0 8px;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #cbd5e1;
            border-radius: 7px;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            margin-top: 25px;
            padding: 13px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 7px;
            cursor: pointer;
            font-size: 16px;
        }

        button:hover {
            background: #1d4ed8;
        }

        a {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #2563eb;
            text-decoration: none;
        }
    </style>
</head>

<body>

    <div class="container">

        <h2>Add New Event</h2>
        <p>Enter the details of the new campus event.</p>

        <form action="${pageContext.request.contextPath}/AdminServlet"
              method="post">
              <input type="hidden" name="csrfToken"
       value="${sessionScope.adminCsrfToken}">

            <label>Event ID</label>
            <input type="number" name="eventId"
                   min="1" required>

            <label>Event Name</label>
            <input type="text" name="eventName"
                   maxlength="100" required>

            <label>Registration Capacity</label>
            <input type="number" name="capacity"
                   min="1" required>

            <button type="submit">Add Event</button>

        </form>

        <a href="${pageContext.request.contextPath}/AdminDashboard.jsp">
            Back to Dashboard
        </a>

    </div>

</body>
</html>
