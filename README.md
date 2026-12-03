# Servlet Login & Registration App

A Java web app for user registration and login, built with **Servlets, JSP and JDBC** on **MySQL**, with the security basics done properly.

> Started as a Full Stack Java Developer bootcamp exercise (RajaShekhar Trainings), then refactored to follow secure coding practices.

## Features
- Register with name, username and password; log in and start a session
- **SQL injection prevention:** every query uses `PreparedStatement` placeholders, never string concatenation
- **Password hashing:** PBKDF2 (HMAC-SHA256) with a random salt per user, so plain-text passwords are never stored
- **Constant-time password check** and the same error message for wrong username or password
- **XSS protection:** user-supplied text is HTML-escaped before it is shown
- **Session fixation protection:** the session id changes on login
- **No hard-coded credentials:** database settings come from environment variables
- `try-with-resources` so connections are always closed

## Tech stack
Java 11, Servlet API 4.0, JSP, JDBC, MySQL, Maven, Apache Tomcat 9

## Project structure
```
src/main/java/com/salman/auth/
  RegisterServlet.java   POST /register
  LoginServlet.java      POST /login
  PasswordUtil.java      PBKDF2 hashing and verification
  DbUtil.java            JDBC connections from environment variables
  HtmlUtil.java          HTML escaping
src/main/webapp/
  index.jsp              login page
  register.jsp           registration page
schema.sql               database and users table
```

## Running locally
1. Create the database: `mysql -u root -p < schema.sql`
2. Set your database credentials:
   ```bash
   export DB_USERNAME=root
   export DB_PASSWORD=yourpassword
   ```
3. Build: `mvn package`
4. Deploy `target/servlet-login-app.war` to Tomcat 9 and open http://localhost:8080/servlet-login-app/
