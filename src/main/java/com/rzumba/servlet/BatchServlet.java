package com.rzumba.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.rzumba.dao.BatchDao;
import com.rzumba.model.Batch;
import com.rzumba.model.Participant;

/**
 * Servlet implementation class BatchServlet
 */
@WebServlet("/Batch")
public class BatchServlet extends HttpServlet {
	
	String url = "jdbc:mysql://localhost:3306/mydb1";
    String dbUsername = "root";
    String dbPassword = "P@ddl3dog";
    
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BatchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		List<Batch> batches = loadBatches();
		request.setAttribute("batches", batches);
		
		Map<Integer, Integer> counts = getParticipantCounts();
		request.setAttribute("counts", counts);

        request.getRequestDispatcher("BatchList.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
request.getRequestDispatcher("BatchData.jsp").forward(request, response);
		
		
		
	}

	List<Batch> loadBatches(){

        String url = "jdbc:mysql://localhost:3306/mydb1";
        String dbUsername = "root";
        String dbPassword = "P@ddl3dog";

        List<Batch> batches = new ArrayList<>();

        String sql = "SELECT * FROM BATCH";

        System.out.println("SQL Query: " + sql);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try(Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {

                    Batch batch = new Batch();

                    batch.setIdBatch(rs.getInt("idBatch"));
                    batch.setBlock(rs.getString("block"));
                    batch.setStatus(rs.getString("status"));
                    


                    batches.add(batch);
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

        return batches;
    }
	
	Map<Integer, Integer>
		getParticipantCounts() {
		
		String url = "jdbc:mysql://localhost:3306/mydb1";
        String dbUsername = "root";
        String dbPassword = "P@ddl3dog";

        Map<Integer, Integer>
        	results = new HashMap<Integer, Integer>();

        String sql = "SELECT COUNT(*), Batch_idBatch FROM participant group by Batch_idBatch";

        System.out.println("SQL Query: " + sql);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try(Connection con = DriverManager.getConnection(url, dbUsername, dbPassword);
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {

                    results.put(rs.getInt("Batch_idBatch"), rs.getInt("COUNT(*)"));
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

        return results;
		
	}

}

