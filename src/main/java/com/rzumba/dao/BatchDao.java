package com.rzumba.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.rzumba.model.Batch;
import com.rzumba.model.Participant;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



public class BatchDao {
	
	 	String url = "jdbc:mysql://localhost:3306/mydb1";
	    String dbUsername = "root";
	    String dbPassword = "P@ddl3dog";  
	   
	 public void updateBatch(Integer batchId) {
	
	    
	    try (Connection con = DriverManager.getConnection(url, dbUsername, dbPassword)) {
	      con.setAutoCommit(false);
	    
	      
	      if (batchId != null) {
	    	  String updateBatch = "UPDATE Batch SET status=? WHERE idBatch=?";
	    	  try(PreparedStatement ps2 = con.prepareStatement(updateBatch)) {
	    		  ps2.setString(1, "active");
	    		  ps2.setInt(2, batchId);
	    		  ps2.executeUpdate();
	    	  }
	      }
	    	

		}catch(SQLException e) {
			e.printStackTrace();
		}
	   
	   }
	 
	 public void newParticipant(Participant participant) {
		 
		 
		 
	 }
	 
	 };



    




    
	


//mySQL logic