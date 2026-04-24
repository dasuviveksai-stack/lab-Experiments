package com.ace.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/students/*")
public class StudentController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String JDBC_URL =
            "jdbc:mysql://localhost:3306/studentdb?useSSL=false&serverTimezone=Asia/Kolkata";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "YOUR_PASSWORD";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null) {
            path = "/list";
        }

        try {
            switch (path) {
                case "/new":
                    req.getRequestDispatcher("/addStudent.jsp").forward(req, resp);
                    break;

                case "/list":
                default:
                    List<Map<String, Object>> students = new ArrayList<>();

                    Class.forName("com.mysql.cj.jdbc.Driver");
                    try (
                            Connection con = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
                            PreparedStatement ps = con.prepareStatement(
                                    "SELECT id, name, email, marks FROM students ORDER BY id");
                            ResultSet rs = ps.executeQuery()
                    ) {
                        while (rs.next()) {
                            Map<String, Object> student = new HashMap<>();
                            student.put("id", rs.getInt("id"));
                            student.put("name", rs.getString("name"));
                            student.put("email", rs.getString("email"));
                            student.put("marks", rs.getInt("marks"));
                            students.add(student);
                        }
                    }

                    req.setAttribute("students", students);
                    req.getRequestDispatcher("/index.jsp").forward(req, resp);
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null) {
            path = "/insert";
        }

        try {
            switch (path) {
                case "/insert":
                default:
                    String name = req.getParameter("name");
                    String email = req.getParameter("email");
                    int marks = Integer.parseInt(req.getParameter("marks"));

                    Class.forName("com.mysql.cj.jdbc.Driver");
                    try (
                            Connection con = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
                            PreparedStatement ps = con.prepareStatement(
                                    "INSERT INTO students(name, email, marks) VALUES (?, ?, ?)")
                    ) {
                        ps.setString(1, name);
                        ps.setString(2, email);
                        ps.setInt(3, marks);
                        ps.executeUpdate();
                    }

                    resp.sendRedirect(req.getContextPath() + "/students/list");
                    break;
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
