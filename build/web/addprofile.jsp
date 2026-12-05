<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Add Student Profile</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <h1>Add Student Profile</h1>

        <% if ("duplicate".equals(request.getParameter("error"))) { %>
            <p style="color:red;">Student ID already exists. Please enter a different ID.</p>
        <% } %>

        <form action="AddProfileServlet2" method="post">
            <label>Student Name</label>
            <input type="text" name="name" required>

            <label>Student ID</label>
            <input type="text" name="id" required>

            <label>Programme</label>
            <input type="text" name="programme" required>

            <label>Email</label>
            <input type="email" name="email" required>

            <label>Hobbies</label>
            <input type="text" name="hobbies" required>

            <label>Self-introduction</label>
            <input type="text" name="introduction" required>

            <input type="submit" value="Add Profile">
            <a href="ViewProfileServlet2">Back to list</a>
        </form>
    </body>
</html>