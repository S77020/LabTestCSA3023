<%-- 
    Document   : book_session
    Created on : 16 Jun 2026, 3:45:33 PM
    Author     : MP3 LECT
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="header.html" %>
<main style="padding: 20px; max-width: 600px; margin: 0 auto;">
    <h2>Book a Driving Session</h2>
    <form method="POST" action="BookSessionServlet">
        <div style="margin-bottom: 15px;">
            <label for="student_name">Student Name:</label><br>
            <input type="text" id="name" name="name" required 
                   style="width: 100%; padding: 8px; margin-top: 5px;">
        </div>
        <div style="margin-bottom: 15px;">
            <label for="branch_location">Branch Location:</label><br>
            <input type="text" id="branch" name="branch" required 
                   placeholder="e.g., Kuala Lumpur, Penang, Johor"
                   style="width: 100%; padding: 8px; margin-top: 5px;">
        </div>
        <div style="margin-bottom: 15px;">
            <label for="lesson_type">Lesson Type:</label><br>
            <input type="text" id="lessonType" name="lessonType" required 
                   placeholder="e.g., Manual Car, Automatic Car, Motorcycle"
                   style="width: 100%; padding: 8px; margin-top: 5px;">
        </div>
        <button type="submit" 
                style="background-color: #4CAF50; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer;">
            Submit Booking
        </button>
    </form>
</main>

<%@ include file="footer.jsp" %>