<%@ page import="com.klef.project.models.*" %>

<%
Admin admin = (Admin) session.getAttribute("admin");
if (admin == null) {
    response.sendRedirect("sessionexpiry.html");
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Home Page</title>
    <link rel="stylesheet" type="text/css" href="resources/css/adminhome.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
    .sidebar ul li a i {
            margin-right: 10px;
            width: 20px;
      </style>
    
</head>
<body>
    <div class="header">
        <div class="logo">
            <img src="images/logo.jpeg" alt="Logo">
        </div>
        <div class="title">
            <h1>Admin Portal</h1>
        </div>
        <div class="user-info">
            <h3>Welcome, <%= admin.getUsername() %></h3>
            <img src="images/admin.jpg" alt="Admin Image" class="circular-image">
        </div>
    </div>
    <div class="container">
        <div class="sidebar">
            <ul>
                <li><a href="facultyreg.jsf"><i class="fas fa-user-plus"></i> Add Faculty</a></li>
                <li><a href="viewallfaculty.jsf"><i class="fas fa-users"></i> View All Faculty</a></li>
                <li><a href="updatefaculty.jsf"><i class="fas fa-user-edit"></i> Update Faculty</a></li>
                <li><a href="studentreg.jsf"><i class="fas fa-user-graduate"></i> Add Student</a></li>
                <li><a href="viewallstudents.jsf"><i class="fas fa-user-friends"></i> View All Students</a></li>
                <li><a href="updatestudent.jsf"><i class="fas fa-user-edit"></i> Update Student</a></li>
                <li><a href="adminlogout.jsp"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
            </ul>
        </div>
        <div class="main-content">
            <!-- Main content goes here -->
        </div>
    </div>
    <div class="footer">
        <p>© 2024 Event Management System. All rights reserved.</p>
    </div>
</body>
</html>