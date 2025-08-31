<%@ page import="com.rzumba.model.Batch" %>
<%@ page import="com.rzumba.dao.BatchDao" %>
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



	String idBatch = request.getParameter("idBatch");
    String block = request.getParameter("block");
    String status= request.getParameter("status");
    
    
    
    
    

%>
    



<h1>Form Submission Successful - JSP</h1>
 
    <p>idBatch : <%= idBatch %></p>
    <p>Block : <%= block %></p>
    <p>Status : <%= status %></p>
    
    <br>
    <a href='BatchServlet'>Go Back to Form</a>

</body>
</html>