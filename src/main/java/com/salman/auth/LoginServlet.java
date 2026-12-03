package com.salman.auth;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final String FIND_USER =
            "SELECT name, password_hash FROM users WHERE username = ?";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        if (username == null || password == null) {
            out.println("<p>Login failed.</p><a href=\"index.jsp\">Try again</a>");
            return;
        }

        try (Connection con = DbUtil.getConnection();
             PreparedStatement st = con.prepareStatement(FIND_USER)) {
            st.setString(1, username.trim());
            try (ResultSet rs = st.executeQuery()) {
                if (rs.next() && PasswordUtil.verify(password, rs.getString("password_hash"))) {
                    request.changeSessionId(); // prevents session fixation
                    HttpSession session = request.getSession();
                    session.setAttribute("name", rs.getString("name"));
                    out.println("<p>Welcome, " + HtmlUtil.escape(rs.getString("name")) + "!</p>");
                } else {
                    // Same message for unknown user or wrong password, so usernames can't be probed.
                    out.println("<p>Invalid username or password.</p>");
                    out.println("<a href=\"index.jsp\">Try again</a>");
                }
            }
        } catch (SQLException e) {
            log("Login failed", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.println("<p>Something went wrong. Please try again later.</p>");
        }
    }
}
