<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Log in</title></head>
<body>
  <h2>Log in</h2>
  <form action="login" method="post">
    <label>Username <input type="text" name="username" required></label><br><br>
    <label>Password <input type="password" name="password" required></label><br><br>
    <button type="submit">Log in</button>
  </form>
  <p>No account? <a href="register.jsp">Register</a></p>
</body>
</html>
