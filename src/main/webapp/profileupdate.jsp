<%@page import="com.klef.project.models.Faculty"%>
<%@page import="com.klef.project.service.FacultyService"%>
<%@page import="javax.naming.InitialContext"%>

<%

int fid = Integer.parseInt(request.getParameter("id"));
String username = request.getParameter("username");
String contact=request.getParameter("contact");
String password = request.getParameter("password");


InitialContext context=new InitialContext();
FacultyService facultyservice=(FacultyService)context.lookup("java:global/EPProject/FacultyServiceImp!com.klef.project.service.FacultyService");
Faculty f=facultyservice.viewfacbyid(fid);
if(f!=null)
{
	Faculty fac=new Faculty();
	fac.setId(fid);
	fac.setUsername(username);
	fac.setContactno(contact);
	fac.setPassword(password);
	
	facultyservice.updateprofile(fac);
	Faculty faculty=facultyservice.viewfacbyid(fid);
	
	session.setAttribute("faculty", faculty);
	response.sendRedirect("facultyprofileupdate.jsp");
	
}
else
{
	out.println("Faculty ID Not Found");

}
%>