import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import profile.bean.ProfileBean;

public class EditProfileServlet2 extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // RETRIEVE
        String oldId = request.getParameter("oldId");
        String name = request.getParameter("name");
        String id = request.getParameter("id");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        ProfileBean bean = new ProfileBean(id, name, programme, email, hobbies, introduction);

        String sql = "UPDATE Profile SET studentID=?, name=?, programme=?, email=?, hobbies=?, introduction=? WHERE studentID=?";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            // try-with-resources closes these even when an error occurs
            try (Connection con = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                 PreparedStatement ps = con.prepareStatement(sql)) {

                // UPDATE (replaces the old details)
                ps.setString(1, bean.getStudentID());
                ps.setString(2, bean.getName());
                ps.setString(3, bean.getProgramme());
                ps.setString(4, bean.getEmail());
                ps.setString(5, bean.getHobbies());
                ps.setString(6, bean.getIntroduction());
                ps.setString(7, oldId);
                ps.executeUpdate();
            }

            } catch (java.sql.SQLException e) {
                if ("23505".equals(e.getSQLState())) {   // duplicate primary key
                    response.getWriter().println(
                        "<script>alert('Student ID already exists.'); history.back();</script>");
                    return;
                }
                throw new ServletException(e);
            } catch (Exception e) {
                throw new ServletException(e);
            }

        response.sendRedirect("ViewProfileServlet2");
    }

    // A direct visit or link click (GET) just goes back to the list
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("ViewProfileServlet2");
    }

    // The form submit (POST) does the update
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}