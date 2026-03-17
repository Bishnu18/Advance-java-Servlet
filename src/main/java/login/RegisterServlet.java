package login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("text/html");
		PrintWriter wr = resp.getWriter();

		String fname = req.getParameter("firstname");
		String lname = req.getParameter("lastname");
		int age = Integer.parseInt(req.getParameter("age"));
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/userauth",
					"root",
					"root");

			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO users(firstname,lastnamel,age,email,password) VALUES(?,?,?,?,?)");

			ps.setString(1, fname);
			ps.setString(2, lname);
			ps.setInt(3, age);
			ps.setString(4, email);
			ps.setString(5, password);

			ps.executeUpdate();

			// HTML Response
			wr.println("<html>");
			wr.println("<head>");
			wr.println("<title>Registration Success</title>");

			wr.println("<style>");
			wr.println("body{");
			wr.println("font-family: Arial; background: linear-gradient(120deg,#6a11cb,#2575fc);");
			wr.println("height:100vh; display:flex; justify-content:center; align-items:center;}");
			wr.println(".card{background:white;padding:40px;border-radius:10px;");
			wr.println("box-shadow:0 5px 20px rgba(0,0,0,0.3); text-align:center;}");
			wr.println("h1{color:green;}");
			wr.println("a{display:inline-block;margin-top:20px;padding:10px 20px;");
			wr.println("background:#007bff;color:white;text-decoration:none;border-radius:5px;}");
			wr.println("a:hover{background:#0056b3;}");
			wr.println("</style>");

			wr.println("</head>");
			wr.println("<body>");

			wr.println("<div class='card'>");
			wr.println("<h1>Account Created Successfully</h1>");
			wr.println("<p>Welcome " + fname + "!</p>");
			wr.println("<p>You can now login to your account.</p>");
			wr.println("<a href='login.html'>Go to Login</a>");
			wr.println("</div>");

			wr.println("</body>");
			wr.println("</html>");

			con.close();

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}