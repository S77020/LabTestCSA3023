/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.lab.model.SessionBean;

public class SessionDAO {

    // Database credentials (change if your MySQL setup is different)
    private final String jdbcURL = "jdbc:mysql://localhost:3306/drivesmart_db";
    private final String jdbcUsername = "root";
    private final String jdbcPassword = "";

    // ---------- 1. Connection method ----------
    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    // ---------- 2. INSERT method (exactly as required) ----------
    public void bookSession(SessionBean session) {
        String sql = "INSERT INTO Training_Sessions (student_name, branch_location, lesson_type, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, session.getName());
            pstmt.setString(2, session.getBranch());
            pstmt.setString(3, session.getLessonType());
            pstmt.setString(4, session.getStatus()); // Usually "Booked"

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------- 3. SELECT ALL method (exactly as required) ----------
    public List<SessionBean> getAllSessions() {
        List<SessionBean> sessions = new ArrayList<>();
        String sql = "SELECT * FROM Training_Sessions ORDER BY branch_location ASC";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("session_id");
                String name = rs.getString("student_name");
                String branch = rs.getString("branch_location");
                String lessonType = rs.getString("lesson_type");
                String status = rs.getString("status");

                // Uses the parameterized constructor of your SessionBean (all fields)
                SessionBean session = new SessionBean(id, name, branch, lessonType, status);
                sessions.add(session);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return sessions;
    }
}
