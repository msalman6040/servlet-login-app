package com.salman.auth;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final String INSERT_USER =
            "INSERT INTO users (name, username, password_hash) VALUES (?, ?, ?)";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String name = trim(request.getParameter("name"));
        String username = trim(request.getParameter("username"));
        String password = request.getParameter("password");

        if (name.isEmpty() || username.isEmpty() || password == null || password.length() < 8) {
            out.println("<p>Please fill in every field. Passwords need at least 8 characters.</p>");
            out.println("<a href=\"register.jsp\">Try again</a>");
            return;
        }

        // Parameterized query: user input is never concatenated into SQL (prevents SQL injection).
        try (Connection con = DbUtil.getConnection();
             PreparedStatement st = con.prepareStatement(INSERT_USER)) {
            st.setString(1, name);
            st.setString(2, username);
            st.setString(3, PasswordUtil.hash(password));
            st.executeUpdate();
            out.println("<p>Registered successfully.</p>");
            out.println("<a href=\"index.jsp\">Log in</a>");
        } catch (SQLIntegrityConstraintViolationException e) {
            out.println("<p>That username is already taken.</p>");
            out.println("<a href=\"register.jsp\">Try again</a>");
        } catch (SQLException e) {
            log("Registration failed", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("<p>Something went wrong. Please try again later.</p>");
        }
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
