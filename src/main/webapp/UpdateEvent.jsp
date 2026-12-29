
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

    if (session == null ||
        !"ADMIN".equals(session.getAttribute("adminRole"))) {

        response.sendRedirect(
            request.getContextPath() + "/AdminLogin.jsp"
        );
        return;
    }

    Object eventId = request.getAttribute("eventId");

    if (eventId == null) {
        response.sendRedirect(
            request.getContextPath() + "/ManageEventsServlet"
        );
        return;
    }

    String eventName =
        (String) request.getAttribute("eventName");

    Object capacity =
        request.getAttribute("capacity");

    String errorMessage =
        (String) request.getAttribute("errorMessage");
%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Update Event</title>

    <style>
        * {
            box-sizing: border-box;
        }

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

        p {
            color: #64748b;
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

        .error {
            color: #dc2626;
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

        <h2>Update Event</h2>

        <p>Modify the event details below.</p>

        <% if (errorMessage != null) { %>
            <p class="error"><%= errorMessage %></p>
        <% } %>

        <form action="${pageContext.request.contextPath}/UpdateEventServlet"
              method="post">

            <input type="hidden"
                   name="csrfToken"
                   value="${sessionScope.adminCsrfToken}">

            <label>Event ID</label>

            <input type="number"
                   name="eventId"
                   value="<%= eventId %>"
                   readonly>

            <label>Event Name</label>

            <input type="text"
                   name="eventName"
                   value="<%= eventName %>"
                   maxlength="100"
                   required>

            <label>Registration Capacity</label>

            <input type="number"
                   name="capacity"
                   value="<%= capacity %>"
                   min="1"
                   required>

            <button type="submit">Save Changes</button>

        </form>

        <a href="${pageContext.request.contextPath}/ManageEventsServlet">
            Back to Manage Events
        </a>

    </div>

</body>
</html>
