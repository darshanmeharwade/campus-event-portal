<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Event | CampusLoop</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="site-header"><div class="page-shell header-inner"><a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a><nav class="header-nav"><a class="nav-link" href="EventsServlet">Explore events</a><a class="nav-link" href="UpdateEvent.jsp">Update event</a><a class="nav-link" href="index.jsp">Home</a></nav></div></header>
<main class="page-shell">
    <section class="page-intro"><p class="eyebrow">Event management</p><h1>Add a new event.</h1><p>Create an event listing and define the maximum number of student registrations it can accept.</p></section>
    <section class="form-layout">
        <aside class="form-aside"><p class="eyebrow">Admin workspace</p><h2>Bring the next campus event to life.</h2><p>Add the event details below. Use a unique event ID and set a capacity greater than zero.</p><div class="aside-points"><div class="aside-point"><span class="aside-check">✓</span>Choose a unique event ID</div><div class="aside-point"><span class="aside-check">✓</span>Use a clear event name</div><div class="aside-point"><span class="aside-check">✓</span>Set the maximum capacity</div></div></aside>
        <div class="content-card form-panel"><h2>Event information</h2><p class="form-desc">All fields are required.</p>
            <form action="AdminServlet" method="post">
                <div class="field"><label for="eventId">Event ID</label><input type="number" id="eventId" name="eventId" placeholder="Enter a unique event ID" min="1" required></div>
                <div class="field"><label for="eventName">Event name</label><input type="text" id="eventName" name="eventName" placeholder="e.g. Annual Tech Symposium" maxlength="100" required></div>
                <div class="field"><label for="capacity">Maximum capacity</label><input type="number" id="capacity" name="capacity" placeholder="Number of available seats" min="1" required></div>
                <div class="form-actions"><button class="btn btn-primary btn-block" type="submit">Add event <span aria-hidden="true">→</span></button></div>
            </form>
            <div class="link-row"><a class="text-link" href="EventsServlet">View events</a><a class="text-link" href="index.jsp">Back to home</a></div>
        </div>
    </section>
</main>
<footer class="bottom-bar"><div class="page-shell bottom-inner"><span><strong>CampusLoop</strong> · Event management</span><span>Admin</span></div></footer>
</body>
</html>
