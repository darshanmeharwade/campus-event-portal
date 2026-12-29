<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Registrations | CampusLoop</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="site-header"><div class="page-shell header-inner">
    <a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a>
    <nav class="header-nav"><a class="nav-link" href="EventsServlet">Explore events</a><a class="nav-link" href="CancelRegistration.jsp">Cancel registration</a><a class="nav-link" href="index.jsp">Home</a></nav>
</div></header>
<main class="page-shell">
    <section class="page-intro"><p class="eyebrow">Your activity</p><h1>My registrations.</h1><p>Review the event registrations associated with your student account.</p></section>
    <section class="content-card content-pad">
        <%
            List<String[]> registrations = (List<String[]>) request.getAttribute("registrations");
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null) {
        %>
            <div class="notice"><span>!</span><span><%= errorMessage %></span></div>
        <%
            } else if (registrations != null && !registrations.isEmpty()) {
        %>
            <div class="section-head"><div><h2>Your event list</h2><p><%= registrations.size() %> registration(s) found</p></div><a class="btn btn-outline" href="EventsServlet">Explore more events</a></div>
            <div class="table-wrap"><table class="data-table">
                <thead><tr><th>Registration No.</th><th>Student name</th><th>Event ID</th><th>Event name</th><th>Registration date</th></tr></thead>
                <tbody>
                    <% for (String[] registration : registrations) { %>
                        <tr><td><%= registration[0] %></td><td><%= registration[1] %></td><td><%= registration[2] %></td><td><%= registration[3] %></td><td><%= registration[4] %></td></tr>
                    <% } %>
                </tbody>
            </table></div>
        <%
            } else {
        %>
            <div class="empty-state"><div class="empty-icon">▤</div><h3>No registrations found</h3><p>You have not registered for any active event yet. Browse the available events to find something to join.</p><a class="btn btn-primary" href="EventsServlet">Explore events <span aria-hidden="true">→</span></a></div>
        <% } %>
        <div class="link-row"><a class="text-link" href="index.jsp">← Back to home</a><a class="text-link" href="CancelRegistration.jsp">Cancel a registration</a></div>
    </section>
</main>
<footer class="bottom-bar"><div class="page-shell bottom-inner"><span><strong>CampusLoop</strong> · College Event Registration System</span><span>My registrations</span></div></footer>
</body>
</html>
