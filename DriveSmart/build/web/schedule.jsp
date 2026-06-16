<%-- 
    Document   : schedule
    Created on : 16 Jun 2026, 3:47:16 PM
    Author     : MP3 LECT
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="header.html" %>
<main style="padding: 20px;">
    <h2>Centralized Training Schedule</h2>
    <table border="1" style="width: 100%; border-collapse: collapse;">
        <thead>
            <tr style="background-color: #003366; color: white;">
                <th>Session ID</th>
                <th>Student Name</th>
                <th>Branch Location</th>
                <th>Lesson Type</th>
                <th>Status</th>
            </tr>
        </thead>
        <tbody>
            <!-- JSTL loop (recommended) -->
            <c:forEach var="session" items="${sessionList}">
                <tr>
                    <td>${session.id}</td>
                    <td>${session.name}</td>
                    <td>${session.branch}</td>
                    <td>${session.lessonType}</td>
                    <td>${session.status}</td>
                </tr>
            </c:forEach>
            <!-- If the list is empty -->
            <c:if test="${empty sessionList}">
                <tr>
                    <td colspan="5" style="text-align: center;">No sessions booked yet.</td>
                </tr>
            </c:if>
        </tbody>
    </table>
    <p><a href="index.jsp">Back to Home</a></p>
</main>

<%@ include file="footer.jsp" %>

<!-- 
   ==========================================================
   Alternative using JSP Scriptlets (if JSTL not available):
   ==========================================================
   <%@ page import="java.util.List, com.lab.model.SessionBean" %>
   <%
       List<SessionBean> sessions = (List<SessionBean>) request.getAttribute("sessionList");
       if(sessions != null && !sessions.isEmpty()) {
           for(SessionBean s : sessions) {
   %>
               <tr>
                   <td><%= s.getId() %></td>
                   <td><%= s.getName() %></td>
                   <td><%= s.getBranch() %></td>
                   <td><%= s.getLessonType() %></td> 
                   <td><%= s.getStatus() %></td>
               </tr>
   <%
           }
       } else {
   %>
           <tr><td colspan="5">No sessions booked yet.</td></tr>
   <%
       }
   %>
   ==========================================================
-->