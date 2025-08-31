<%@ page import="com.rzumba.model.Participant" %>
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
	
	<form action='FormParticipant' method='post'>
	<label for='name'>Name:</label>
	<input type='text' id='name' name='name' required><br><br>
	<label for='phone'>Phone:</label>
	<input type='text' id='phone' name='phone' required><br><br>
	<label for='address'>Address:</label>
	<input type='text' id='address' name='address' required><br><br>
	<label for='block'>Time Block:</label>
	<input type='text' id='block' name='block' required><br><br>
	<label for='status'>Status:</label>
	<input type='text' id='status' name='status' required><br><br>
	<label for='Batch_idBatch'>Batch ID:</label>
	<input type='text' id='Batch_idBatch' name='Batch_idBatch' required><br><br>
	<input type='submit' value='Submit'>
	
	
	</form>
    
</body>
</html>