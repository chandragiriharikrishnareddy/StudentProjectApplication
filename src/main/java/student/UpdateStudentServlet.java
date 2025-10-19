package student;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	private static final String url = "jdbc:mysql://localhost:3306/harikrishnareddy";
    private static final String username = "root";
    private static final String password = "Harikrishna@999";

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("studentName");
        String email = request.getParameter("studentEmail");
        String phone=request.getParameter("studentPhone");
        String dob=request.getParameter("studentDob");
        String gender=request.getParameter("studentGender");
        String dept=request.getParameter("studentDept");
        String address=request.getParameter("studentAddress");
        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(url, username, password);

            // Prepare SQL query
            String query = "UPDATE students SET name=?, email=?, phone=?, dob=?, gender=?, dept=?, address=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2,  email);
            ps.setString(3, phone);
            ps.setString(4,  dob);
            ps.setString(5,  gender);
            ps.setString(6, dept);
            ps.setString(7,  address);
            ps.setInt(8, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                out.println("<h3>✅ Student updated successfully!</h3>");
            } else {
                out.println("<h3>⚠️ Student ID not found!</h3>");
            }

            con.close();
        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }

}
