
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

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
    <title>Admin Dashboard</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            color: #1e293b;
        }

        header {
            background: #101827;
            color: white;
            padding: 22px 8%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        main {
            max-width: 1100px;
            margin: 50px auto;
            padding: 20px;
        }

        .welcome {
            margin-bottom: 30px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 22px;
        }

        .card {
            background: white;
            padding: 28px;
            border-radius: 14px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.06);
        }

        .card h3 {
            margin-top: 0;
        }

        .card p {
            color: #64748b;
            line-height: 1.5;
        }

        .btn {
            display: inline-block;
            padding: 12px 18px;
            margin-top: 12px;
            border-radius: 8px;
            background: #2563eb;
            color: white;
            text-decoration: none;
        }

        .logout {
    color: white;
    background: transparent;
    cursor: pointer;
    font-size: 14px;
    border: 1px solid #64748b;
    padding: 10px 15px;
    border-radius: 8px;
}
    </style>
</head>

<body>

    <header>
        <h2>CampusLoop Admin</h2>
        <form action="${pageContext.request.contextPath}/AdminLogoutServlet"
      method="post">

    <input type="hidden" name="csrfToken"
           value="${sessionScope.adminCsrfToken}">

    <button type="submit" class="logout">
        Logout
    </button>

</form>
    </header>

    <main>

        <div class="welcome">
            <h1>Administrator Dashboard</h1>
            <p>Manage campus events and registrations.</p>
        </div>

        <div class="cards">

            <div class="card">
                <h3>Add New Event</h3>
                <p>Create a new campus event and set its registration capacity.</p>
                <a class="btn"
                   href="${pageContext.request.contextPath}/AddEvent.jsp">
                    Add Event
                </a>
            </div>

            <div class="card">
                <h3>Manage Events</h3>
                <p>Update existing event details and manage event availability.</p>
                <a class="btn"
                   href="${pageContext.request.contextPath}/ManageEventsServlet">
                    Manage Events
                </a>
            </div>

        </div>

    </main>

</body>
</html>
