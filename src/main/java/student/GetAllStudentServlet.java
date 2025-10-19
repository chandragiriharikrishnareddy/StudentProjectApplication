package student;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/GetAllStudentServlet")
public class GetAllStudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Database details
    private static final String url = "jdbc:mysql://localhost:3306/harikrishnareddy";
    private static final String username = "root";
    private static final String password = "Harikrishna@999";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection con = DriverManager.getConnection(url, username, password);

            // Query to get all students
            String query = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            // HTML Header
            out.println("<html><head><title>All Students</title></head>");
            out.println("<body style='font-family:Arial,sans-serif;background-color:#eef2f7;'>");
            out.println("<h2 style='text-align:center;color:#333;'>All Student Details</h2>");
            out.println("<div style='display:flex;justify-content:center;'>");

            out.println("<table style='border-collapse:collapse;width:80%;"
                    + "box-shadow:0 4px 12px rgba(0,0,0,0.2);border-radius:8px;overflow:hidden;'>");

            out.println("<tr style='background-color:#198754;color:white;font-size:18px;'>"
                    + "<th style='padding:12px;'>ID</th>"
                    + "<th style='padding:12px;'>Name</th>"
                    + "<th style='padding:12px;'>email</th>"
                    + "<th style='padding:12px;'>phone</th>"
                    + "<th style='padding:12px;'>dob</th>"
                    + "<th style='padding:12px;'>gender</th>"
                    + "<th style='padding:12px;'>dept</th>"
                    + "<th style='padding:12px;'>address</th>"
                    + "</tr>");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                out.println("<tr style='background-color:#f9f9f9;text-align:center;font-size:16px;'>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getInt("id") + "</td>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getString("name") + "</td>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getString("email") + "</td>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getString("phone") + "</td>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getDate("dob") + "</td>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getString("gender") + "</td>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getString("dept") + "</td>");
                out.println("<td style='padding:10px;border:1px solid #ddd;'>" + rs.getString("address") + "</td>");
                out.println("</tr>");
            }

            if (!hasData) {
                out.println("<tr><td colspan='4' style='text-align:center;padding:10px;'>No students found.</td></tr>");
            }

            out.println("</table>");
            out.println("</div>");
            out.println("<div style='text-align:center;margin-top:20px;'>"
                    + "<a href='index.html' "
                    + "style='text-decoration:none;background-color:#198754;color:white;"
                    + "padding:10px 20px;border-radius:5px;'>Back</a></div>");
            out.println("</body></html>");

            con.close();
        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}
