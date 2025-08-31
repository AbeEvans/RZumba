package com.rzumba.servlet;

import com.rzumba.dao.ParticipantDao;
import com.rzumba.model.Participant;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FormParticipant
 */
@WebServlet("/FormParticipant")
public class FormParticipant extends HttpServlet {
	
	String url = "jdbc:mysql://localhost:3306/mydb1";
    String dbUsername = "root";
    String dbPassword = "P@ddl3dog";
    
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FormParticipant() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		request.getRequestDispatcher("Participant_Form.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		
		String name = request.getParameter("name");
		String phone = request.getParameter("phone");
		String address = request.getParameter("address");
		String block = request.getParameter("block");
		String status = request.getParameter("status");
		int batchId = Integer.parseInt(request.getParameter("Batch_idBatch"));
		
		ParticipantDao dao = new ParticipantDao();
		
		Participant participant = new Participant();
		
		participant.setName(name);
		participant.setPhone(phone);
		participant.setAddress(address);
		participant.setBlock(block);
		participant.setStatus(status);
		participant.setBatch_idBatch(batchId);
		
		dao.createParticipant(participant);
    	
        request.getRequestDispatcher("Participant_Data.jsp").forward(request, response);
		
	}

}
