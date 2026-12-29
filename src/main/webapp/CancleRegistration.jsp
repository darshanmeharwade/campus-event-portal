<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cancel Registration | CampusLoop</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="site-header"><div class="page-shell header-inner"><a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a><nav class="header-nav"><a class="nav-link" href="MyRegistrationsServlet">My registrations</a><a class="nav-link" href="EventsServlet">Explore events</a><a class="nav-link" href="index.jsp">Home</a></nav></div></header>
<main class="page-shell">
    <section class="page-intro"><p class="eyebrow">Registration management</p><h1>Cancel a registration.</h1><p>Enter the event ID for the registration you want to cancel. This action removes your registration for that event.</p></section>
    <section class="form-layout">
        <aside class="form-aside"><p class="eyebrow">Before you continue</p><h2>Double-check the event ID.</h2><p>Make sure the ID belongs to the event you intend to leave. You can review your current registrations before submitting.</p><div class="aside-points"><div class="aside-point"><span class="aside-check">✓</span>Check your registration list</div><div class="aside-point"><span class="aside-check">✓</span>Confirm the correct event ID</div><div class="aside-point"><span class="aside-check">✓</span>Submit the cancellation request</div></div></aside>
        <div class="content-card form-panel"><h2>Cancellation details</h2><p class="form-desc">Enter the event ID to continue.</p>
            <form action="CancelRegistrationServlet" method="post">
                <div class="field"><label for="eventId">Event ID</label><input type="number" id="eventId" name="eventId" min="1" placeholder="Enter the event ID" required></div>
                <div class="form-actions"><button class="btn btn-danger btn-block" type="submit">Cancel registration</button></div>
            </form>
            <div class="link-row"><a class="text-link" href="MyRegistrationsServlet">Review my registrations</a><a class="text-link" href="index.jsp">Back to home</a></div>
        </div>
    </section>
</main>
<footer class="bottom-bar"><div class="page-shell bottom-inner"><span><strong>CampusLoop</strong> · Registration management</span><span>Cancel registration</span></div></footer>
</body>
</html>
