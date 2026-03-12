package httpServelet;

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

public class HttpServletProject extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String fname = req.getParameter("firstname");
		String lname = req.getParameter("lastname");
		int age = Integer.parseInt(req.getParameter("age"));
		PrintWriter pw = resp.getWriter();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/user","root","root");
			PreparedStatement ps = con
					.prepareStatement("insert into userdata(firstname, lastname, age) values (?, ?, ?)");
			ps.setString(1, fname);
			ps.setString(2, lname);
			ps.setInt(3, age);

			ps.executeUpdate();
			System.out.println("update successfully");
			pw.println("<html><body bgcolor='hotpink'>"

					+ "<h1>MR " + fname + " inserted successfully</h1>" + "</body></html>");

		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			pw.println("<html><body bgcolor='hotpink'>" + "<h1>user detail not submitted sucessfully</h1>"
					+ "</body></html>");
			e.printStackTrace();

		}

	}
}
