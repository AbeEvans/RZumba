<%@ page import="com.rzumba.model.Participant" %>
<%@ page import="java.util.List" %>
<%@ page import="java.sql.*" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Participant DataBase</title>
</head>
<body>


   
    <h1>Add a new Participant here</h1>
    <br>


<%

   
     List<Participant> participants = (List<Participant>)request.getAttribute("participants");
%>
     <table border='1'>
       <tr>
         <th>idParticipant</th>
         <th>name</th>
         <th>phone</th>
         <th>address</th>
         <th>block</th>
         <th>status</th>
         <th>Batch_idBatch</th>
       </tr>
       
<%
       for (Participant participant : participants) {
       %>
         <tr>
          <td><%= participant.getIdParticipant() %></td>
          <td><%= participant.getName() %> </td>
          <td><%= participant.getPhone() %></td>
          <td><%= participant.getAddress() %></td>
          <td><%= participant.getBlock() %></td>
          <td><%= participant.getStatus() %></td>
          <td><%= participant.getBatch_idBatch() %></td>
         </tr>
  <% } %>

     </table>
     <br>
     <a href='ParticipantServlet'>Try Again</a>

</body>
</html>