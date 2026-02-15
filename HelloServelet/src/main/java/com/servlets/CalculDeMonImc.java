package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class CalculDeMonImc
 */
@WebServlet("/CalculDeMonImc")
public class CalculDeMonImc extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CalculDeMonImc() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String poids=request.getParameter("poids");
		String taille= request.getParameter("taille");
		response.setContentType("text/html"); 
		
		PrintWriter out = response.getWriter(); 
        out.println("<!DOCTYPE html>"); 
        out.println("<html>"); 
        out.println("<head>"); 
        out.println("<meta charset=\"utf-8\" />"); 
        out.println("<title>Calcul de Monlmc</title>");
        out.println("</head>"); 
        out.println("<body>"); 
        if(poids!=null && taille!=null) {
        	try {
        		double poidss=Double.parseDouble(poids);
        		double ttaille=Double.parseDouble(taille);
        		
        		//double IMC=poidss/(ttaille*ttaille); pour ex3
        		Imc imcCalculator=new Imc(ttaille,poidss);
        		double imc=imcCalculator.calcul();
        		
        		
        		
        		out.println("<h2>Poids: "+poidss+"</h2>");
        		out.println("<h2>Taille: "+ttaille+"</h2>");
        		out.println("<h2>Votre IMC est: "+String.format("%.2f",imc)+"</h2>");
        		
        	}catch(NumberFormatException e) {
        		out.println("<p style='color:red'>Erreur : poids et taille doivent être des nombres valides.</p>");
        	}
        }else {
        	out.println("<p style='color:red'>Paramètres manquants. Utilisez ?poids=xx&taille=xx dans l'URL.</p>");
        }
        //out.println("<button>calculer</button>"); 
        //out.println("<br><br>");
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

//1)  J'ai declare mon objet Imc dans la methode doGet()
//2)  Il est construit dans la meme methode doGet() juste avant d'appeler calcul()
//3)  Portee locale à la methode doGet()
