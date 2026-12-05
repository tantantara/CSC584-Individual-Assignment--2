import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DeleteProfileServlet2 extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection con = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                 PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM Profile WHERE studentID=?")) {
                ps.setString(1, id);
                ps.executeUpdate();
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(e);
        }

        response.sendRedirect("ViewProfileServlet2");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("deleteprofile.jsp");
    }
}