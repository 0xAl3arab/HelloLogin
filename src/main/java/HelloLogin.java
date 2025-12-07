
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;


public class HelloLogin extends HttpServlet{
	public void doPost (HttpServletRequest req , HttpServletResponse res) throws IOException , ServletException {
		String nom = req.getParameter("nom");
		String prenom = req.getParameter("prenom");
		
		PrintWriter page = res.getWriter();
		res.setContentType("text/html");
		page.println("Bonjour Mr <b>"+nom +" "+ prenom +" " +"</b>Have a great day");
	}
}
