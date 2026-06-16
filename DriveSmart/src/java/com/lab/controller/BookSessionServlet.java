/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.lab.controller;
import com.lab.dao.SessionDAO;
import com.lab.model.SessionBean;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BookSessionServlet")
public class BookSessionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private SessionDAO sessionDAO;

    @Override
    public void init() {
        sessionDAO = new SessionDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Retrieve parameters using names that match the HTML form fields
        String name = request.getParameter("name");
        String branch = request.getParameter("branch");
        String lessonType = request.getParameter("lessonType");

        // 2. Create JavaBean and set status to "Booked" (default)
        SessionBean session = new SessionBean();
        session.setName(name);
        session.setBranch(branch);
        session.setLessonType(lessonType);
        session.setStatus("Booked");   // as required

        // 3. Save using DAO
        sessionDAO.bookSession(session);

        // 4. Redirect to ScheduleServlet as specified
        response.sendRedirect("ScheduleServlet");
    }
}