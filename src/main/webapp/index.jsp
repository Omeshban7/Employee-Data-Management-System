<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%> 
   <%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <center>
    <h3>Employee Registration</h3>
    <hr>
    <form action="req1" method="post" enctype="multipart/form-data">
    <table border="0">
      <tr>
        <td align="right">ID:</td>
        <td><input type="text" name="id" value="0"></td>
      </tr>
       <tr>
        <td align="right">Name:</td>
        <td><input type="text" name="name"></td>
      </tr>
       <tr>
        <td align="right">Designation:</td>
        <td><input type="text" name="designation"></td>
      </tr>
       <tr>
        <td align="right">Company:</td>
        <td><input type="text" name="company"></td>
      </tr>
       <tr>
        <td align="right">Salary:</td>
        <td><input type="text" name="salary" value="0"></td>
      </tr>
      <tr>
        <td align="right">Upload Image:</td>
        <td><input type="file" name="image"></td>
      </tr>
      <tr>
        <td align="right">Upload Document:</td>
        <td><input type="file" name="document"></td>
      </tr>
      <tr>
        <td colspan="2" align="center">
        <input type="submit" name="b1" value="Add">
         <input type="submit" name="b1" value="Delete">
          <input type="submit" name="b1" value="Display">
        </td>
      </tr>
    </table>
    </form>
    <font color="red">${msg}</font>
      <h3>List of Employees</h3>
        <hr color="red">
        <form action="req2" method="get">
        <input type="text" name="s1" placeholder="search by any">
        <input type="submit" name="b1" value="Search" >
        </form>
        ${msg1}
        <table border="1">
           <th>ID</th>
           <th>Image</th>
           <th>Name</th>
           <th>Designation</th>
           <th>Company</th>
           <th>Salary</th>
           <th>Document</th>
           <th>Action</th>
           <c:forEach var="e" items="${employees}">
             <tr>
                <td align="right">${e.id}</td>
                <td><img src="findimagebyid/${e.id}" height="100" width="80"></td>
                <td>${e.name }</td>
                <td>${e.designation }</td>
                <td>${e.company }</td>
                <td align="right">${e.salary }</td>
                <td align="center"><font size="3"><a href="finddocumentbyid/${e.id}" target="_blank">View</a>&nbsp &nbsp
                
                <a href="finddocumentbyid/${e.id}" download>Download</a>
                </font></td>
                <td><font size="3"><a href="deletebyid?b1=delete&id=${e.id}">Delete</a>&nbsp&nbsp
                <a href="findbyid?b1=display&id=${e.id}">View</a>
                </font></td>
             </tr>
           </c:forEach>
        </table>
</center>
</body>
</html>