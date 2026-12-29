
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CampusLoop | College Events</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">

</head>

<body>

<!-- HEADER -->

<header class="site-header">

    <div class="page-shell header-inner">

        <a class="brand"
           href="${pageContext.request.contextPath}/index.jsp">

            <span class="brand-mark">C</span>

            <span class="brand-name">
                CampusLoop
                <small>College event portal</small>
            </span>

        </a>

        <nav class="header-nav" aria-label="Main navigation">

            <a class="nav-link"
               href="${pageContext.request.contextPath}/EventsServlet">
                Explore events
            </a>

            <% if (session.getAttribute("regNo") != null) { %>

                <a class="nav-link"
                   href="${pageContext.request.contextPath}/MyRegistrationsServlet">
                    My registrations
                </a>

                <a class="nav-link strong"
                   href="${pageContext.request.contextPath}/LogoutServlet">
                    Logout
                </a>

            <% } else { %>

                <a class="nav-link"
                   href="${pageContext.request.contextPath}/Login.jsp">
                    Student Login
                </a>

                <a class="nav-link strong"
                   href="${pageContext.request.contextPath}/sign.jsp">
                    Create account
                </a>

            <% } %>

            <a class="nav-link"
               href="${pageContext.request.contextPath}/AdminLogin.jsp">
                Admin Login
            </a>

        </nav>

    </div>

</header>


<!-- MAIN CONTENT -->

<main class="page-shell">

    <!-- HERO SECTION -->

    <section class="hero">

        <div>

            <p class="eyebrow">
                Your campus, your calendar
            </p>

            <h1>
                Make room for
                <span class="gradient-text">
                    what's happening.
                </span>
            </h1>

            <p class="hero-copy">
                Discover college events, reserve your place,
                and keep every registration organised in one
                simple space.
            </p>

            <div class="hero-actions">

                <a class="btn btn-primary"
                   href="${pageContext.request.contextPath}/EventsServlet">

                    Explore events
                    <span aria-hidden="true">→</span>

                </a>

                <a class="btn btn-outline"
                   href="${pageContext.request.contextPath}/registration.jsp">

                    Register for an event

                </a>

            </div>

            <div class="hero-note">

                <span class="note-dot"></span>

                One place to discover, join, and manage campus events.

            </div>

        </div>


        <!-- HERO ART -->

        <div class="hero-art" aria-hidden="true">

            <div class="art-glow"></div>

            <div class="art-orbit"></div>

            <div class="art-mini one">

                <span class="mini-dot"></span>

                Discover something new

            </div>

            <div class="art-card">

                <div class="art-card-top">

                    <span class="art-chip">
                        Campus calendar
                    </span>

                    <span class="art-symbol">✦</span>

                </div>

                <h3>Make it memorable.</h3>

                <p>
                    Your next campus experience starts here.
                </p>

                <div class="art-line"></div>

                <div class="art-row">
                    <span>Explore events</span>
                    <strong>01 / Browse</strong>
                </div>

                <div class="art-row">
                    <span>Reserve your place</span>
                    <strong>02 / Join</strong>
                </div>

                <div class="art-row">
                    <span>Track your plans</span>
                    <strong>03 / Manage</strong>
                </div>

            </div>

            <div class="art-mini two">
                ✧ &nbsp;Built for campus life
            </div>

        </div>

    </section>


    <!-- QUICK ACCESS -->

    <section aria-labelledby="actions-title">

        <div class="section-head">

            <div>

                <p class="eyebrow">
                    Quick access
                </p>

                <h2 id="actions-title">
                    What would you like to do?
                </h2>

                <p>
                    Choose an action to continue.
                </p>

            </div>

        </div>


        <div class="action-grid">


            <!-- EXPLORE EVENTS -->

            <a class="action-card"
               href="${pageContext.request.contextPath}/EventsServlet">

                <span class="card-arrow">↗</span>

                <span class="action-icon">▦</span>

                <h3>Explore events</h3>

                <p>
                    Browse active college events and check
                    their available capacity.
                </p>

            </a>


            <!-- REGISTER FOR EVENT -->

            <a class="action-card"
               href="${pageContext.request.contextPath}/registration.jsp">

                <span class="card-arrow">↗</span>

                <span class="action-icon">✎</span>

                <h3>Register for an event</h3>

                <p>
                    Submit your details to register for
                    a selected campus event.
                </p>

            </a>


            <% if (session.getAttribute("regNo") != null) { %>


                <!-- MY REGISTRATIONS -->

                <a class="action-card"
                   href="${pageContext.request.contextPath}/MyRegistrationsServlet">

                    <span class="card-arrow">↗</span>

                    <span class="action-icon">▤</span>

                    <h3>My registrations</h3>

                    <p>
                        Review the events linked to your
                        student account.
                    </p>

                </a>


                <!-- CANCEL REGISTRATION -->

                <a class="action-card"
                   href="${pageContext.request.contextPath}/CancelRegistration.jsp">

                    <span class="card-arrow">↗</span>

                    <span class="action-icon">−</span>

                    <h3>Cancel a registration</h3>

                    <p>
                        Cancel your registration using
                        the relevant event ID.
                    </p>

                </a>


                <!-- STUDENT LOGOUT -->

                <a class="action-card"
                   href="${pageContext.request.contextPath}/LogoutServlet">

                    <span class="card-arrow">↗</span>

                    <span class="action-icon">⇥</span>

                    <h3>Logout</h3>

                    <p>
                        End your current student session.
                    </p>

                </a>


            <% } else { %>


                <!-- CREATE STUDENT ACCOUNT -->

                <a class="action-card"
                   href="${pageContext.request.contextPath}/sign.jsp">

                    <span class="card-arrow">↗</span>

                    <span class="action-icon">＋</span>

                    <h3>Create an account</h3>

                    <p>
                        Set up your student account before
                        registering for events.
                    </p>

                </a>


                <!-- STUDENT LOGIN -->

                <a class="action-card"
                   href="${pageContext.request.contextPath}/Login.jsp">

                    <span class="card-arrow">↗</span>

                    <span class="action-icon">↗</span>

                    <h3>Student login</h3>

                    <p>
                        Sign in to access your
                        student registration details.
                    </p>

                </a>


            <% } %>


            <!-- ADMINISTRATOR PORTAL -->

            <a class="action-card"
               href="${pageContext.request.contextPath}/AdminLogin.jsp">

                <span class="card-arrow">↗</span>

                <span class="action-icon">⚙</span>

                <h3>Administrator portal</h3>

                <p>
                    Authorized administrators can log in
                    to manage campus events.
                </p>

            </a>


        </div>

    </section>

</main>


<!-- FOOTER -->

<footer class="bottom-bar">

    <div class="page-shell bottom-inner">

        <span>

            <strong>CampusLoop</strong>
            · College Event Registration System

        </span>

        <span class="bottom-links">

            <a href="${pageContext.request.contextPath}/EventsServlet">
                Events
            </a>

            <a href="${pageContext.request.contextPath}/MyRegistrationsServlet">
                My registrations
            </a>

            <a href="${pageContext.request.contextPath}/index.jsp">
                Home
            </a>

        </span>

    </div>

</footer>

</body>
</html>
