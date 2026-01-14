<%@page import="javax.naming.InitialContext"%>
<%@page import="com.klef.project.models.*"%>
<%@page import="com.klef.project.service.*"%>

<%

int id=Integer.parseInt(request.getParameter("id"));
String name = request.getParameter("name");
String contact = request.getParameter("contact");
String password = request.getParameter("password");

InitialContext context = new InitialContext();

StudentService studentService=(StudentService)context.lookup("java:global/EPProject/StudentServiceImp!com.klef.project.service.StudentService");
Student s=studentService.viewstudentbyid(id);

if(s!=null)
{
	Student stu=new Student();
	stu.setId(id);
	stu.setName(name);
	stu.setContactno(contact);
	stu.setPassword(password);
	
	studentService.updateprofile(stu);
	
	Student student=studentService.viewstudentbyid(id);
	session.setAttribute("student", student);
	
	response.sendRedirect("studentprofileupdate.jsp");
	
}
%>