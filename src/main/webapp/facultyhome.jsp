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
    <title>Faculty Home Page</title>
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
        </div>
    </div>
    <div class="footer">
        <p>© 2024 Event Management System. All rights reserved.</p>
    </div>
</body>
</html>


