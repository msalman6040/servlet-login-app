<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Register</title></head>
<body>
  <h2>Create an account</h2>
  <form action="register" method="post">
    <label>Full name <input type="text" name="name" required></label><br><br>
    <label>Username <input type="text" name="username" required></label><br><br>
    <label>Password <input type="password" name="password" minlength="8" required></label><br><br>
    <button type="submit">Register</button>
  </form>
  <p>Already registered? <a href="index.jsp">Log in</a></p>
</body>
</html>
