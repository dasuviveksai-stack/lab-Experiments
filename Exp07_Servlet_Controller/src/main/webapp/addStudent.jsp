<%@ page contentType="text/html; charset=UTF-8" %>
<html>
<head>
  <title>Add Student</title>
</head>
<body>
  <h2>Add Student</h2>

  <form action="<%=request.getContextPath()%>/students/insert" method="post">
    Name:
    <input type="text" name="name" required>
    <br><br>

    Email:
    <input type="email" name="email" required>
    <br><br>

    Marks:
    <input type="number" name="marks" required>
    <br><br>

    <button type="submit">Save</button>
  </form>

  <br>
  <a href="<%=request.getContextPath()%>/students/list">Back to List</a>
</body>
</html>
