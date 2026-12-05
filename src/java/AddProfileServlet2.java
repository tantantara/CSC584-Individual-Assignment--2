import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import profile.bean.ProfileBean;

public class AddProfileServlet2 extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        // 1. Receive the form data
        String name = request.getParameter("name");
        String id = request.getParameter("id");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        // 2. Put it in a ProfileBean
        ProfileBean bean = new ProfileBean(id, name, programme, email, hobbies, introduction);

        // 3. Store it in the database using JDBC
        String sql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) "
                + "VALUES (?,?,?,?,?,?)";

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            Connection con = DriverManager.getConnection(
                "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bean.getStudentID());
            ps.setString(2, bean.getName());
            ps.setString(3, bean.getProgramme());
            ps.setString(4, bean.getEmail());
            ps.setString(5, bean.getHobbies());
            ps.setString(6, bean.getIntroduction());
            ps.executeUpdate();

            ps.close();
            con.close();

            // 4. Show the saved profile
            request.setAttribute("profile", bean);
            request.getRequestDispatcher("profile.jsp").forward(request, response);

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
    }

    // A direct visit or link click (GET) just opens the form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("addprofile.jsp");
    }

    // The form submit (POST) does the insert
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}