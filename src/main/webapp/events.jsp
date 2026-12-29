<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Explore Events | CampusLoop</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="site-header"><div class="page-shell header-inner">
    <a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a>
    <nav class="header-nav"><a class="nav-link" href="index.jsp">Home</a><a class="nav-link" href="MyRegistrationsServlet">My registrations</a><a class="nav-link strong" href="registration.jsp">Register</a></nav>
</div></header>
<main class="page-shell">
    <section class="page-intro"><p class="eyebrow">Find your next experience</p><h1>Explore active events.</h1><p>Browse the events currently available for student registration. Choose an event to continue to its registration form.</p></section>
    <%
        List<String[]> events = (List<String[]>) request.getAttribute("events");
        String errorMessage = (String) request.getAttribute("errorMessage");
        if (errorMessage != null) {
    %>
        <div class="notice"><span>!</span><span><%= errorMessage %></span></div>
    <%
        } else if (events != null && !events.isEmpty()) {
    %>
        <div class="section-head"><div><h2>Available now</h2><p><%= events.size() %> event(s) listed</p></div></div>
        <section class="events-grid">
            <% for (String[] event : events) { %>
                <article class="event-card">
                    <div class="event-top"><span class="event-index">#<%= event[0] %></span><span class="status-pill">Active</span></div>
                    <h3><%= event[1] %></h3>
                    <div class="event-meta">
                        <div><small>Maximum capacity</small><strong><%= event[2] %> seats</strong></div>
                        <a class="btn btn-primary" href="registration.jsp?eventId=<%= event[0] %>">Register <span aria-hidden="true">→</span></a>
                    </div>
                </article>
            <% } %>
        </section>
    <%
        } else {
    %>
        <div class="empty-state"><div class="empty-icon">▦</div><h3>No active events yet</h3><p>There are currently no active events to display. Check again later or return to the home page.</p><a class="btn btn-outline" href="index.jsp">Back to home</a></div>
    <% } %>
    <div class="link-row"><a class="text-link" href="index.jsp">← Back to home</a><a class="text-link" href="MyRegistrationsServlet">View my registrations</a></div>
</main>
<footer class="bottom-bar"><div class="page-shell bottom-inner"><span><strong>CampusLoop</strong> · College Event Registration System</span><span>Discover · Register · Participate</span></div></footer>
</body>
</html>
