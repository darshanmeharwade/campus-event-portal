<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Event Registration | CampusLoop</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="site-header"><div class="page-shell header-inner">
    <a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a>
    <nav class="header-nav"><a class="nav-link" href="EventsServlet">Explore events</a><a class="nav-link" href="MyRegistrationsServlet">My registrations</a><a class="nav-link" href="index.jsp">Home</a></nav>
</div></header>
<main class="page-shell">
    <section class="page-intro"><p class="eyebrow">Save your place</p><h1>Event registration.</h1><p>Enter the details associated with your student account and choose the event you want to join.</p></section>
    <section class="form-layout">
        <aside class="form-aside"><p class="eyebrow">One step closer</p><h2>Be part of the experience.</h2><p>Complete the registration details carefully. Your registration will be checked against your logged-in student account.</p><div class="aside-points"><div class="aside-point"><span class="aside-check">✓</span>Use your student account details</div><div class="aside-point"><span class="aside-check">✓</span>Confirm the correct event ID</div><div class="aside-point"><span class="aside-check">✓</span>Choose your registration date</div></div></aside>
        <div class="content-card form-panel">
            <h2>Registration details</h2><p class="form-desc">All fields are required.</p>
            <form action="RegisterServlet" method="post">
                <div class="field"><label for="regNo">Student registration number</label><input type="number" id="regNo" name="regNo" placeholder="Enter your registration number" min="1" required></div>
                <div class="field"><label for="name">Student name</label><input type="text" id="name" name="name" placeholder="Enter your full name" required></div>
                <div class="field"><label for="eventId">Event ID</label><input type="number" id="eventId" name="eventId" placeholder="Enter the event ID" min="1" required><span class="field-note">You can find the event ID on the Explore Events page.</span></div>
                <div class="field"><label for="regDate">Registration date</label><input type="date" id="regDate" name="regDate" required></div>
                <div class="form-actions"><button class="btn btn-primary btn-block" type="submit">Submit registration <span aria-hidden="true">→</span></button></div>
            </form>
            <div class="link-row"><a class="text-link" href="EventsServlet">Browse events</a><a class="text-link" href="index.jsp">Back to home</a></div>
        </div>
    </section>
</main>
<footer class="bottom-bar"><div class="page-shell bottom-inner"><span><strong>CampusLoop</strong> · College Event Registration System</span><span>Registration</span></div></footer>
<script>
    var params = new URLSearchParams(window.location.search);
    var eventId = params.get("eventId");
    if (eventId) {
        document.getElementById("eventId").value = eventId;
    }
</script>
</body>
</html>
