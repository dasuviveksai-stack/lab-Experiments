<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List,java.util.Map" %>
<html>
<head>
  <title>Students</title>
  <style>
    table { border-collapse: collapse; }
    th, td { border: 1px solid #000; padding: 8px; }
  </style>
</head>
<body>
  <h2>Students List</h2>
  <a href="<%=request.getContextPath()%>/students/new">Add New Student</a>
  <br><br>

  <table>
    <tr>
      <th>ID</th>
      <th>Name</th>
      <th>Email</th>
      <th>Marks</th>
    </tr>

    <%
      List students = (List) request.getAttribute("students");
      if (students != null) {
          for (Object obj : students) {
              Map student = (Map) obj;
    %>
    <tr>
      <td><%= student.get("id") %></td>
      <td><%= student.get("name") %></td>
      <td><%= student.get("email") %></td>
      <td><%= student.get("marks") %></td>
    </tr>
    <%
          }
      }
    %>
  </table>
</body>
</html>
