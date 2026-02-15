package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


/**
 * Servlet implementation class BonjourServlet
 */
@WebServlet("/BonjourServlet")
public class BonjourServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BonjourServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("text/html"); 
		
		PrintWriter out = response.getWriter(); 
        out.println("<!DOCTYPE html>"); 
        out.println("<html>"); 
        out.println("<head>"); 
        out.println("<meta charset=\"utf-8\" />"); 
        out.println("<title>Test</title>"); 
        out.println("</head>"); 
        out.println("<body>"); 
        out.println("<h1>Bonjour !</h1>"); 
        out.println("<p>Ceci est un affichage depuis la servlet :  <h2> BonjourServlet  < /h2> </p>"); 
        out.println("</body>"); 
        out.println("</html>"); 
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
