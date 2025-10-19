package student;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	private final String url = "jdbc:mysql://localhost:3306/harikrishnareddy";
    private final String username = "root";       
    private final String password = "Harikrishna@999"; 

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("studentName");
        String email = request.getParameter("studentEmail");
        String phone=request.getParameter("studentPhone");
        String dob=request.getParameter("studentDob");
        String gender=request.getParameter("studentGender");
        String dept=request.getParameter("studentDept");
        String address=request.getParameter("studentAddress");

        Connection conn = null;
        PreparedStatement ps = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url,username,password);

 
            String sql = "INSERT INTO students(name, email, phone, dob, gender, dept,address) VALUES(?, ?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, dob);
            ps.setString(5, gender);
            ps.setString(6, dept);
            ps.setString(7, address);
            int rowsInserted = ps.executeUpdate();

            if (rowsInserted > 0) {
                response.getWriter().println("Student added successfully!");
            } else {
                response.getWriter().println("Error adding student.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Exception: " + e.getMessage());
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}
