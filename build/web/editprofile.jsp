<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String id        = request.getParameter("id");
    String name      = request.getParameter("name");
    String programme = request.getParameter("programme");
    String email     = request.getParameter("email");
    String hobbies   = request.getParameter("hobbies");
    String introduction = request.getParameter("introduction");
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Edit Student Profile</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Edit Student Profile</h1>

        <form action="EditProfileServlet2" method="post">
            <input type="hidden" name="oldId" value="<%= id %>">

            <label>Student Name</label>
            <input type="text" name="name" value="<%= name %>" required>

            <label>Student ID</label>
            <input type="text" name="id" value="<%= id %>" required>

            <label>Programme</label>
            <input type="text" name="programme" value="<%= programme %>" required>

            <label>Email</label>
            <input type="email" name="email" value="<%= email %>" required>

            <label>Hobbies</label>
            <input type="text" name="hobbies" value="<%= hobbies %>" required>

            <label>Self-introduction</label>
            <input type="text" name="introduction" value="<%= introduction %>" required>

            <input type="submit" value="Save Changes">
            <a href="ViewProfileServlet2">Back to list</a>
        </form>
    </body>
</html>