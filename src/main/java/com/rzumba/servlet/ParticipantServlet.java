package com.rzumba.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rzumba.model.Participant;




/**
 * Servlet implementation class Participant
 */
@WebServlet("/Participant")
public class ParticipantServlet extends HttpServlet {
	
	
    
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ParticipantServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

       
        List<Participant> participants = loadParticipants();
        

        request.setAttribute("participants", participants);

        request.getRequestDispatcher("ParticipantList.jsp").forward(request, response);
        
        
        
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		
		request.getRequestDispatcher("Participant_Data.jsp").forward(request, response);
		
		
		
	}

	List<Participant> loadParticipants(){

        String url = "jdbc:mysql://localhost:3306/mydb1";
        String dbUsername = "root";
        String dbPassword = "P@ddl3dog";

        List<Participant> particpants = new ArrayList<>();

        String sql = "SELECT * FROM PARTICIPANT";

        
        
        System.out.println("SQL Query: " + sql);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try(Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {

                    Participant participant = new Participant();

                    participant.setIdParticipant(rs.getInt("idParticipant"));
                    participant.setName(rs.getString("name"));
                    participant.setPhone(rs.getString("phone"));
                    participant.setAddress(rs.getString("address"));
                    participant.setBlock(rs.getString("block"));
                    participant.setStatus(rs.getString("status"));
                    participant.setBatch_idBatch(rs.getInt("Batch_idBatch"));

                    particpants.add(participant);
                }
            }
            catch (SQLException e) {
                e.printStackTrace();
            }
        }
        catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        }

        return particpants;
    }

}

