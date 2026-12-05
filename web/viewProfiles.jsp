<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, java.net.URLEncoder, profile.bean.ProfileBean"%>
<%
    List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
    if (profiles == null) {
        response.sendRedirect("ViewProfileServlet2");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <title>View Profiles</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Student Profiles</h1>

        <table>
            <tr>
                <th>No</th>
                <th>Student ID</th>
                <th>Name</th>
                <th>Programme</th>
                <th>Email</th>
                <th>Hobbies</th>
                <th>Introduction</th>
                <th>Action</th>
            </tr>
            <%
                int no = 0;
                for (ProfileBean p : profiles) {
                    no++;
                    String editLink = "editprofile.jsp?id=" + URLEncoder.encode(p.getStudentID(), "UTF-8")
                            + "&name=" + URLEncoder.encode(p.getName(), "UTF-8")
                            + "&programme=" + URLEncoder.encode(p.getProgramme(), "UTF-8")
                            + "&email=" + URLEncoder.encode(p.getEmail(), "UTF-8")
                            + "&hobbies=" + URLEncoder.encode(p.getHobbies(), "UTF-8")
                            + "&introduction=" + URLEncoder.encode(p.getIntroduction(), "UTF-8");
            %>
            <tr>
                <td><%= no %></td>
                <td><%= p.getStudentID() %></td>
                <td><%= p.getName() %></td>
                <td><%= p.getProgramme() %></td>
                <td><%= p.getEmail() %></td>
                <td><%= p.getHobbies() %></td>
                <td><%= p.getIntroduction() %></td>
                <td><a href="<%= editLink %>">Edit</a></td>
            </tr>
            <% } %>
        </table>

        <a href="addprofile.jsp" class="btn btn-primary">Add New Profile</a>
        <a href="index.html" class="btn btn-secondary">Home</a>
        <a href="ViewProfileServlet2?page=delete" class="btn btn-secondary">Delete Profile</a>
    </body>
</html>