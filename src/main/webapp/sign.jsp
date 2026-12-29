<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Account | CampusLoop</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="site-header"><div class="page-shell header-inner"><a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a><nav class="header-nav"><a class="nav-link" href="EventsServlet">Explore events</a><a class="nav-link" href="index.jsp">Home</a></nav></div></header>
<main class="page-shell auth-wrap">
    <section class="auth-card">
        <div class="auth-visual"><a class="brand" href="index.jsp"><span class="brand-mark">C</span><span class="brand-name">CampusLoop<small>College event portal</small></span></a><div><h1>Start showing up for more.</h1><p>Create your student account to register for events and keep track of your campus plans.</p></div></div>
        <div class="auth-form"><p class="auth-kicker">Get started</p><h2>Create your account</h2><p>Fill in your student details below.</p>
            <form action="SignupServlet" method="post">
                <div class="field"><label for="regNo">Student registration number</label><input type="number" id="regNo" name="regNo" placeholder="Registration number" min="1" step="1" required></div>
                <div class="field"><label for="name">Full name</label><input type="text" id="name" name="name" placeholder="Your full name" required></div>
                <div class="field"><label for="email">Email address</label><input type="email" id="email" name="email" placeholder="name@example.com" required></div>
                <div class="field"><label for="password">Password</label><input type="password" id="password" name="password" placeholder="Create a password" required></div>
                <div class="form-actions"><button class="btn btn-primary btn-block" type="submit">Create account <span aria-hidden="true">→</span></button></div>
            </form>
            <div class="auth-footer">Already registered? <a href="Login.jsp">Login</a><br><br><a href="index.jsp">← Back to home</a></div>
        </div>
    </section>
</main>
</body>
</html>
