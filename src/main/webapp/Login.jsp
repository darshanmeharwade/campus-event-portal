<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Login | CampusLoop</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="site-header"><div class="page-shell header-inner"><a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a><nav class="header-nav"><a class="nav-link" href="EventsServlet">Explore events</a><a class="nav-link" href="index.jsp">Home</a></nav></div></header>
<main class="page-shell auth-wrap">
    <section class="auth-card">
        <div class="auth-visual"><a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a><div><h1>Your campus plans, all in one place.</h1><p>Sign in to manage your event registrations and stay connected with campus activities.</p></div></div>
        <div class="auth-form"><p class="auth-kicker">Welcome back</p><h2>Student login</h2><p>Enter your registration number and password to continue.</p>
            <form action="LoginServlet" method="post">
                <div class="field"><label for="regNo">Registration number</label><input type="number" id="regNo" name="regNo" placeholder="Your student registration number" min="1" required></div>
                <div class="field"><label for="password">Password</label><input type="password" id="password" name="password" placeholder="Enter your password" required></div>
                <div class="form-actions"><button class="btn btn-primary btn-block" type="submit">Login <span aria-hidden="true">→</span></button></div>
            </form>
            <div class="auth-footer">New to CampusLoop? <a href="Signup.jsp">Create an account</a><br><br><a href="index.jsp">← Back to home</a></div>
        </div>
    </section>
</main>
</body>
</html>
