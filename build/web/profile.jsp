<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="profile.bean.ProfileBean"%>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
%>
<!DOCTYPE html>
<html>
    <head>
        <title>Profile Saved</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="css/style.css">
    </head>
    <body>
        <div class="container mt-4">
            <h1 class="mb-4">Profile Saved</h1>
            <div class="alert alert-success">Profile saved successfully.</div>

            <p><b>Student ID:</b> <%= p.getStudentID() %></p>
            <p><b>Name:</b> <%= p.getName() %></p>
            <p><b>Programme:</b> <%= p.getProgramme() %></p>
            <p><b>Email:</b> <%= p.getEmail() %></p>
            <p><b>Hobbies:</b> <%= p.getHobbies() %></p>
            <p><b>Introduction:</b> <%= p.getIntroduction() %></p>

            <a href="addprofile.jsp" class="btn btn-primary">Add Another</a>
            <a href="ViewProfileServlet2" class="btn btn-secondary">View All Profiles</a>
        </div>
    </body>
</html>