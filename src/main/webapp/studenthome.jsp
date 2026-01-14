
<%@page import="com.klef.project.models.*" %>
<%
Student student=(Student)session.getAttribute("student");
if (student == null) {
    response.sendRedirect("studentsessionexpiry.html");
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Home Page</title>
    <link rel="stylesheet" type="text/css" href="resources/css/adminhome.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css" />
    <style>
        /* Additional styles for icons */
        .sidebar ul li a i {
            margin-right: 10px;
            width: 20px; /* Fixed width for icons */
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="logo">
            <img src="images/logo.jpeg" alt="Logo">
        </div>
        <div class="title">
            <h1>Student Portal</h1>
        </div>
        <div class="user-info">
        
            <h3>Welcome, <%= student.getName() %>(Student)</h3>
            <img src="images/student.jpg" alt="Student Image" class="circular-image">
            <br>
        </div>
    </div>
    <div class="container">
        <div class="sidebar">
            <ul>
              <li><a href="studentprofile.jsp"><i class="fas fa-user"></i> Profile</a></li>
                <li><a href="studentprofileupdate.jsp"><i class="fas fa-user-edit"></i> Update Profile</a></li>
                <li><a href="registerevent.jsf"><i class="fas fa-calendar-check"></i> Register To Events</a></li>
                <li><a href="studentlogout.jsp"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
              
            </ul>
        </div>
        <div class="main-content">
        </div>
    </div>
    <div class="footer">
        <p>© 2024 Event Management System. All rights reserved.</p>
    </div>
</body>
</html>


