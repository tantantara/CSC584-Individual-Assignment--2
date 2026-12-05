import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import profile.bean.ProfileBean;

public class ViewProfileServlet2 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<ProfileBean> profiles = new ArrayList<>();

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            try (Connection con = DriverManager.getConnection(
                        "jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM Profile");
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    profiles.add(new ProfileBean(
                            rs.getString("studentID"),
                            rs.getString("name"),
                            rs.getString("programme"),
                            rs.getString("email"),
                            rs.getString("hobbies"),
                            rs.getString("introduction")));
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(e);
        }

        request.setAttribute("profiles", profiles);

        // ?page=delete opens the delete page, otherwise the list
        String page = "delete".equals(request.getParameter("page"))
                ? "deleteprofile.jsp" : "viewProfiles.jsp";
        request.getRequestDispatcher(page).forward(request, response);
    }
}