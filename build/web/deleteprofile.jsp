<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, profile.bean.ProfileBean"%>
<%
    List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
    if (profiles == null) {
        response.sendRedirect("ViewProfileServlet2?page=delete");
        return;
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Delete Profile</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Delete Student Profile</h1>

        <form action="DeleteProfileServlet2" method="post" onsubmit="return confirm('Delete this profile?')">
            <label>Select Profile</label>
            <select name="id" required>
                <% for (ProfileBean p : profiles) { %>
                <option value="<%= p.getStudentID() %>"><%= p.getStudentID() %> - <%= p.getName() %></option>
                <% } %>
            </select>

            <input type="submit" value="Delete">
            <a href="ViewProfileServlet2">Back to list</a>
        </form>
    </body>
</html>