<%@ page import="com.rzumba.model.Participant" %>
<%@ page import="com.rzumba.dao.ParticipantDao" %>
<%@ page import="java.util.List" %>
<%@ page import="java.sql.*" %>
<%@ page import="java.util.*" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Participant Data</title>
</head>
<body>
<% 



    String name = request.getParameter("name");
    String phone = request.getParameter("phone");
    String address = request.getParameter("address");
    String block = request.getParameter("block");
    String status= request.getParameter("status");
    String batch_idBatch = request.getParameter("Batch_idBatch");
    
    
    
    

%>
    



<h1>Form Submission Successful - JSP</h1>
    <p>Name: <%= name %> </p>
    <p>Phone: <%= phone %> </p>
    <p>Address: <%= address %></p>
    <p>Block : <%= block %></p>
    <p>Status : <%= status %></p>
    <p>Batch_idBatch : <%= batch_idBatch %></p>
    <br>
    <a href='FormParticipant'>Go Back to Form</a>

</body>
</html>