<%@page import="com.klef.project.models.*"%>
<%@page import="com.klef.project.service.*" %>
<%@page import="javax.ejb.EJB"%>

<%
    Faculty f = (Faculty) session.getAttribute("faculty");
    if (f == null) {
        response.sendRedirect("facultysessionexpiry.html");
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Faculty Profile</title>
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
        
            <h3>Welcome, <%= f.getUsername() %>(Faculty)</h3>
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
        <h3 align="center" style="color: #003366; font-family: Arial, sans-serif; border-bottom: 2px solid #003366; padding-bottom: 10px; margin-bottom: 20px;">Update Faculty Profile</h3>
<center>
    <form method="post" action="profileupdate.jsp" style="background-color: #f9f9f9; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0, 0, 0, 0.1); width: 50%;">
        <table style="width: 100%; border-collapse: collapse;">
            <tr>
                <td style="padding: 10px; font-family: Arial, sans-serif; color: #333;"><b>ID</b></td>
                <td style="padding: 10px;"><input type="number" name="id" value="<%=f.getId() %>" readonly required style="width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px;"></td>
            </tr>
            <tr>
                <td style="padding: 10px; font-family: Arial, sans-serif; color: #333;"><b>Username</b></td>
                <td style="padding: 10px;"><input type="text" name="username" value="<%=f.getUsername() %>" required style="width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px;"></td>
            </tr>
            <tr>
                <td style="padding: 10px; font-family: Arial, sans-serif; color: #333;"><b>Contact No</b></td>
                <td style="padding: 10px;"><input type="number" name="contact" value="<%=f.getContactno() %>" required style="width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px;"></td>
            </tr>
            <tr>
                <td style="padding: 10px; font-family: Arial, sans-serif; color: #333;"><b>Password</b></td>
                <td style="padding: 10px;"><input type="password" name="password" value="<%=f.getPassword() %>" required style="width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px;"></td>
            </tr>
            <tr align="center">
                <td colspan="2" style="padding: 20px;">
                    <input type="submit" value="Update" style="background-color: #4CAF50; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; margin-right: 10px;">
                    <input type="reset" value="Clear" style="background-color: #f44336; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer;">
                </td>
            </tr>
        </table>
    </form>
</center>
        
        
        
        
        </div>
    </div>
    <div class="footer">
        <p>© 2024 Event Management System. All rights reserved.</p>
    </div>
</body>
</html>


