package student;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/GetStudentServlet")
public class GetStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Database connection details
    private static final String url = "jdbc:mysql://localhost:3306/harikrishnareddy";
    private static final String username = "root";
    private static final String password = "Harikrishna@999";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(url, username, password);

            // Prepare SQL query
            String query = "SELECT * FROM students WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            out.println("<html><head><title>Student Details</title>");
            out.println("<link rel='stylesheet' href='GetStudent.css'>");
            out.println("</head><body>");
            	if (rs.next()) {
            	    out.println("<h2 style='text-align:center; color:#333;'>Student Details</h2>");
            	    out.println("<div style='display:flex; justify-content:center;'>");
            	    out.println("<table style='border-collapse:collapse; width:60%; "
            	            + "box-shadow:0 4px 12px rgba(0,0,0,0.2); border-radius:8px; overflow:hidden;'>");

            	    out.println("<tr style='background-color:#198754; color:white; font-size:18px;'>"
            	            + "<th style='padding:12px;'>ID</th>"
            	            + "<th style='padding:12px;'>Name</th>"
            	            + "<th style='padding:12px;'>Email</th>"
            	            + "<th style='padding:12px;'>phone</th>"
            	            + "<th style='padding:12px;'>dob</th>"
            	            + "<th style='padding:12px;'>gender</th>"
            	            + "<th style='padding:12px;'>dept</th>"
            	            + "<th style='padding:12px;'>address</th>"
            	            + "</tr>");

            	    out.println("<tr style='background-color:#f9f9f9; text-align:center; font-size:16px;'>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getInt("id") + "</td>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString("name") + "</td>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString("email") + "</td>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString("phone") + "</td>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getDate("dob") + "</td>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString("gender") + "</td>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString("dept") + "</td>");
            	    out.println("<td style='padding:10px; border:1px solid #ddd;'>" + rs.getString("address") + "</td>");
            	    out.println("</tr>");
            	    out.println("</table>");
            	    out.println("</div>");
            	}else {
                out.println("<h3 style='text-align:center; color:red;'>⚠️ No student found with ID: " + id + "</h3>");
            }

            out.println("</body></html>");
            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}
