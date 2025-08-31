package com.rzumba.dao;

import java.util.Scanner;

import com.rzumba.model.Participant;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;



public class ParticipantDao {

	String url = "jdbc:mysql://localhost:3306/mydb1";
    String dbUsername = "root";
    String dbPassword = "P@ddl3dog";
    
	 public static void main(String[] args) {

	
	ParticipantDao dao = new ParticipantDao();
	
    Participant participant = new Participant();
    
    try(Scanner scan = new Scanner(System.in)){
    	
    	System.out.println("Enter name: ");
    	participant.setName(scan.nextLine());
    	
    	System.out.println("Enter phone: ");
    	participant.setPhone(scan.nextLine());

        System.out.println("Enter address: ");
        participant.setAddress(scan.nextLine());

        System.out.println("Enter block: ");
        participant.setBlock(scan.nextLine());

        System.out.println("Enter status: ");
        participant.setStatus(scan.nextLine());
        
        System.out.println("Enter batchId: ");
        participant.setBatch_idBatch(scan.nextInt());
    	
    }
    
    System.out.println(participant);
    dao.createParticipant(participant);
    
    
 }
	 
	 public void createParticipant(Participant participant) {
		 
		 String sql = "INSERT INTO PARTICIPANT (name, phone, address, block, status, Batch_idBatch) VALUES ";
		    
		    sql += "('" + participant.getName() + "', '" + participant.getPhone() + "', '" + participant.getAddress()
		    + "', '" + participant.getBlock() + "', '" + participant.getStatus() +"', '" + participant.getBatch_idBatch() + "')";
		    
		    System.out.println("SQL Query: " + sql);
		    
		    try {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            
		    try(Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
		    		Statement stmt = con.createStatement()) {
		    	
		    	int rows = stmt.executeUpdate(sql);
		    	
		    	System.out.println("Rows Affected: " + rows);
		    	
		    }
		    catch (SQLException e) {
		    	e.printStackTrace();
		    }
		    }catch (ClassNotFoundException e) {
	            System.out.println("MySQL JDBC Driver not found.");
	            e.printStackTrace();
		    }
	 }
}

//mySQL logic