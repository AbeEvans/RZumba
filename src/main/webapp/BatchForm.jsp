<%@ page import="com.rzumba.model.Batch" %>
<%@ page import="java.util.List" %>
<%@ page import="java.sql.*" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Enter new participants here</title>
</head>
<body>

	<h1>Participant Form JSP</h1>
	
	<form action='BatchServlet' method='post'>
	
	<label for='block'>Time Block:</label>
	<input type='text' id='block' name='block' required><br><br>
	<label for='status'>Status:</label>
	<input type='text' id='status' name='status' required><br><br>
	<label for='idBatch'>Batch ID:</label>
	<input type='text' id='idBatch' name='idBatch' required><br><br>
	<input type='submit' value='Submit'>
	
	
	</form>
    
</body>
</html>