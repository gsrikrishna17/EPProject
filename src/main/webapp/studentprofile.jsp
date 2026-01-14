<%@page import="com.klef.project.models.*"%>
<%
Student stu=(Student)session.getAttribute("student");
if (stu == null) {
    response.sendRedirect("studentsessionexpiry.html");
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Student Profile Page</title>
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
        
            <h3>Welcome, <%= stu.getName() %>(Student)</h3>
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
                                <li><a href="registeredevents.jsf"><i class="fas fa-calendar-check"></i> Registerd For Events</a></li>
                
                <li><a href="studentlogout.jsp"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
              
              
            </ul>
        </div>
        <div class="main-content">
        <center>
        <h3 style="color: #003366; font-family: Arial, sans-serif; border-bottom: 2px solid #003366; padding-bottom: 10px; margin-bottom: 20px;">Student Profile</h3>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>ID:</strong> <%= stu.getId() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Name:</strong> <%= stu.getName() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Gender:</strong> <%= stu.getGender() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Department:</strong> <%= stu.getDepartment() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Email:</strong> <%= stu.getEmail() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Contact No:</strong> <%= stu.getContactno() %></h2>
</div>
        
        
        </center>
        
        </div>
    </div>
    <div class="footer">
        <p>© 2024 Event Management System. All rights reserved.</p>
    </div>
</body>
</html>


