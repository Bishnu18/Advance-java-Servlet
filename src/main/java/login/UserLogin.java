package login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UserLogin extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");
		PrintWriter wr = resp.getWriter();

		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		if(email.equals("bishnu@gmail.com")&& password.equals("1234")) { 
			RequestDispatcher rd=req.getRequestDispatcher("Home.html");
			rd.forward(req, resp);
		}else {
			RequestDispatcher rd=req.getRequestDispatcher("login.html");
			rd.include(req, resp);
		}

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/userauth",
					"root",
					"root");

			PreparedStatement ps = con.prepareStatement(
					"SELECT * FROM users WHERE email=? AND password=?");

			ps.setString(1, email);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			wr.println("<html>");
			wr.println("<head>");
			wr.println("<title>Login Result</title>");

			wr.println("<style>");
			wr.println("body{font-family:Arial;background:linear-gradient(120deg,#6a11cb,#2575fc);");
			wr.println("height:100vh;display:flex;justify-content:center;align-items:center;margin:0;}");
			wr.println(".card{background:white;padding:40px;border-radius:10px;");
			wr.println("box-shadow:0 5px 20px rgba(0,0,0,0.3);text-align:center;width:350px;}");
			wr.println("h2{margin-bottom:20px;}");
			wr.println(".success{color:green;}");
			wr.println(".error{color:red;}");
			wr.println("a{display:inline-block;margin-top:15px;padding:10px 20px;");
			wr.println("background:#007bff;color:white;text-decoration:none;border-radius:5px;}");
			wr.println("a:hover{background:#0056b3;}");
			wr.println("</style>");

			wr.println("</head>");
			wr.println("<body>");
			wr.println("<div class='card'>");

			if (rs.next()) {

				String fname = rs.getString("firstname");

				wr.println("<h2 class='success'>Login Successful</h2>");
				wr.println("<p>Welcome, " + fname + "!</p>");
				wr.println("<p>You have successfully logged into your account.</p>");
				wr.println("<a href='Home.html'>Go to Home</a>");

			} else {

				wr.println("<h2 class='error'>Invalid Email or Password</h2>");
				wr.println("<p>Please check your credentials and try again.</p>");
				wr.println("<a href='login.html'>Try Again</a>");
			}

			wr.println("</div>");
			wr.println("</body>");
			wr.println("</html>");

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}