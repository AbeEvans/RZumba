<%@ page import="com.rzumba.model.Batch" %>
<%@ page import="java.util.List" %>
<%@ page import="java.sql.*" %>
<%@ page import="java.util.Map" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Batch DataBase</title>
</head>
<body>


   
    <h1>view batches here</h1>
    <br>


<%

   
     List<Batch> batches = (List<Batch>)request.getAttribute("batches");
	Map<Integer, Integer> counts = (Map<Integer, Integer>)request.getAttribute("counts");
%>
     <table border='1'>
       <tr>
         <th>idBatch</th>
         <th>block</th>
         <th>status</th>
         <th>#Participants</th>
       </tr>
       
<%
       for (Batch batch : batches) {
    	   Integer count = counts.get(batch.getIdBatch());
       %>
         <tr>
          <td><%= batch.getIdBatch() %></td>
          <td><%= batch.getBlock() %></td>
          <td><%= batch.getStatus() %></td>
           <td><%= count %></td>
          
         </tr>
  <% } %>

     </table>
     <br>
     <a href='BatchServlet'>Try Again</a>

</body>
</html>