<%@page import="com.klef.project.models.*"%>
<%Faculty faculty=(Faculty)session.getAttribute("faculty");
if(faculty==null)
{
	response.sendRedirect("facultysessionexpiry.html");
}
%>

<!DOCTYPE html>
<html>
<head>
    <title>Faculty Profile Page</title>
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
            <h1>Faculty Portal</h1>
        </div>
        <div class="user-info">
        
            <h3>Welcome, <%= faculty.getUsername() %>(Faculty)</h3>
            <img src="images/faculty.jpg" alt="Faculty Image" class="circular-image">
            <br>
        </div>
    </div>
    <div class="container">
        <div class="sidebar">
            <ul>
              <li><a href="facultyprofile.jsp"><i class="fas fa-user"></i> Profile</a></li>
                <li><a href="facultyprofileupdate.jsp"><i class="fas fa-user-edit"></i> Update Profile</a></li>
                <li><a href="facultyviewallstudents.jsf"><i class="fas fa-users"></i> View All Students</a></li>
                <li><a href="addevent.jsf"><i class="fas fa-calendar-plus"></i> Add Event</a></li>
                <li><a href="viewallevents.jsf"><i class="fas fa-calendar-alt"></i> View All Events</a></li>
                <li><a href="facultylogout.jsp"><i class="fas fa-sign-out-alt"></i> Logout</a></li>
              
              
            </ul>
        </div>
        <div class="main-content">
        <center>
        <h3 style="color: #003366; font-family: Arial, sans-serif; border-bottom: 2px solid #003366; padding-bottom: 10px; margin-bottom: 20px;">Faculty Profile</h3>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>ID:</strong> <%= faculty.getId() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>UserName:</strong> <%= faculty.getUsername() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Gender:</strong> <%= faculty.getGender() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Department:</strong> <%= faculty.getDepartment() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Email:</strong> <%= faculty.getEmail() %></h2>
</div>
<div style="font-family: Arial, sans-serif; color: #333; margin-bottom: 20px;">
    <h2><strong>Contact No:</strong> <%= faculty.getContactno() %></h2>
</div>
        
        
        </center>
        
        </div>
    </div>
    <div class="footer">
        <p>© 2024 Event Management System. All rights reserved.</p>
    </div>
</body>
</html>


