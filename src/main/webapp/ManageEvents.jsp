
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    if (session == null ||
        !"ADMIN".equals(session.getAttribute("adminRole"))) {

        response.sendError(403, "Admin access required.");
        return;
    }

    List<String[]> events =
        (List<String[]>) request.getAttribute("events");

    String errorMessage =
        (String) request.getAttribute("errorMessage");
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Manage Events</title>

    <style>

        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 30px;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            color: #1e293b;
        }

        .container {
            max-width: 1100px;
            margin: 30px auto;
            background: white;
            padding: 30px;
            border-radius: 14px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.06);
        }

        h2 {
            margin-top: 0;
        }

        .table-wrapper {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
        }

        th, td {
            padding: 15px;
            text-align: left;
            border-bottom: 1px solid #e2e8f0;
        }

        th {
            background: #101827;
            color: white;
        }

        tr:hover {
            background: #f8fafc;
        }

        .active {
            color: #15803d;
            font-weight: bold;
        }

        .inactive {
            color: #dc2626;
            font-weight: bold;
        }

        .actions {
            white-space: nowrap;
        }

        .edit-link {
            display: inline-block;
            padding: 8px 12px;
            margin-right: 5px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .action-form {
            display: inline-block;
        }

        .deactivate-btn {
            padding: 8px 12px;
            background: #dc2626;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }

        .deactivate-btn:hover {
            background: #b91c1c;
        }

        .btn {
            display: inline-block;
            padding: 12px 18px;
            margin-top: 20px;
            background: #2563eb;
            color: white;
            text-decoration: none;
            border-radius: 7px;
        }

        .error {
            color: #dc2626;
        }

    </style>

</head>

<body>

    <div class="container">

        <h2>Manage Campus Events</h2>

        <p>View and manage all campus events.</p>

        <% if (errorMessage != null) { %>

            <p class="error"><%= errorMessage %></p>

        <% } %>

        <div class="table-wrapper">

            <table>

                <tr>
                    <th>Event ID</th>
                    <th>Event Name</th>
                    <th>Capacity</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>

                <% if (events != null && !events.isEmpty()) { %>

                    <% for (String[] event : events) { %>

                        <tr>

                            <td><%= event[0] %></td>

                            <td><%= event[1] %></td>

                            <td><%= event[2] %></td>

                            <td>

                                <% if ("Active".equals(event[3])) { %>

                                    <span class="active">Active</span>

                                <% } else { %>

                                    <span class="inactive">Inactive</span>

                                <% } %>

                            </td>

                            <td class="actions">

                                <!-- Edit button -->
                                <a class="edit-link"
                                   href="${pageContext.request.contextPath}/UpdateEventServlet?eventId=<%= event[0] %>">

                                    Edit

                                </a>

                                <% if ("Active".equals(event[3])) { %>

                                    <!-- Deactivate button -->
                                    <form class="action-form"
                                          action="${pageContext.request.contextPath}/DeactivateEventServlet"
                                          method="post"
                                          onsubmit="return confirm('Deactivate this event?');">

                                        <input type="hidden"
                                               name="eventId"
                                               value="<%= event[0] %>">

                                        <input type="hidden"
                                               name="csrfToken"
                                               value="${sessionScope.adminCsrfToken}">

                                        <button class="deactivate-btn"
                                                type="submit">

                                            Deactivate

                                        </button>

                                    </form>

                                <% } else { %>

                                    <span>Already inactive</span>

                                <% } %>

                            </td>

                        </tr>

                    <% } %>

                <% } else { %>

                    <tr>
                        <td colspan="5">No events found.</td>
                    </tr>

                <% } %>

            </table>

        </div>

        <a class="btn"
           href="${pageContext.request.contextPath}/AdminDashboard.jsp">

            Back to Dashboard

        </a>

    </div>

</body>

</html>

