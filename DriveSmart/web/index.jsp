<%-- 
    Document   : index
    Created on : 16 Jun 2026, 3:40:25 PM
    Author     : MP3 LECT
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!-- Include static header -->
<%@ include file="header.html" %>
<!-- Main Content – Navigation Menu -->
<main style="padding: 50px; text-align: center;">
    <h2>Welcome to the DriveSmart Management Portal</h2>
    <p>Select a module to begin:</p>
    <nav style="margin-top: 30px;">
        <a href="book_session.jsp" 
           style="display: inline-block; margin: 10px 20px; padding: 15px 30px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 5px; font-size: 18px;">
            📅 Book a Session
        </a>
        <a href="ScheduleServlet" 
           style="display: inline-block; margin: 10px 20px; padding: 15px 30px; background-color: #008CBA; color: white; text-decoration: none; border-radius: 5px; font-size: 18px;">
            📊 View Schedule Dashboard
        </a>
    </nav>
</main>

<!-- Include dynamic footer -->
<%@ include file="footer.jsp" %>