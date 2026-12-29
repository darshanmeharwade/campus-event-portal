CAMPUSLOOP JSP UI REDESIGN

Contents
- index.jsp
- events.jsp
- registration.jsp
- Login.jsp
- Signup.jsp and signup.jsp (case-compatibility alias)
- Admin.jsp
- UpdateEvent.jsp
- CancelRegistration.jsp and CancleRegistration.jsp (old spelling alias)
- MyRegistration.jsp (view required by MyRegistrationServlet)
- assets/css/style.css

INSTALLATION
1. Make a backup of your current JSP files.
2. Copy the JSP files into the same web root folder where your current JSP files live (usually WebContent or src/main/webapp).
3. Copy the assets folder into that same web root folder. Keep the path assets/css/style.css.
4. Keep your existing Java Servlets, RegistrationDAO, DBconnection, database, and mappings unchanged.
5. Run the project and test the user flows listed below.

PRESERVED FORM CONTRACTS
- LoginServlet: POST parameters regNo, password
- SignupServlet: POST parameters regNo, name, email, password
- RegisterServlet: POST parameters regNo, name, eventId, regDate
- AdminServlet: POST parameters eventId, eventName, capacity
- CancelRegistrationServlet: POST parameter eventId
- UpdateEvent.jsp: POST URL UpdateEventServlet; parameters eventId, eventName, capacity
- EventsServlet and MyRegistrationsServlet links are unchanged.
- events.jsp still reads request attributes events and errorMessage.
- MyRegistration.jsp reads registrations and errorMessage; each registration row uses indices 0 through 4 as set in MyRegistrationServlet.

IMPORTANT EXISTING BACKEND LIMITATIONS FOUND IN THE SUPPLIED CODE
- No UpdateEventServlet.java was included. The DAO has updateEvent(...), but the supplied JSP posts to UpdateEventServlet and no servlet mapping for that URL was present in the supplied files. The update form will not work until that servlet exists. This UI package deliberately does not invent or change backend logic.
- AdminServlet, LoginServlet, SignUpServlet, RegisterServlet, CancelRegistrationServlet, and LogOutServlet write their own response HTML. Those response screens are not redesigned here because the request was to leave servlet code unchanged.

SMOKE TEST
1. Open index.jsp and confirm the CSS loads.
2. Open EventsServlet and confirm event cards appear; test a Register link and verify eventId pre-fills.
3. Test login and signup form submissions.
4. Test add event and cancellation.
5. Open MyRegistrationsServlet and confirm the five displayed columns.
6. Do not expect UpdateEvent.jsp to submit successfully until UpdateEventServlet is provided.
