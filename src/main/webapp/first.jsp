<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
<h3>Employee Details</h3>
<hr>
<form action="req1" method="post" enctype="multipart/form-data">
    <table border="1">
      <tr>
       <td align="center" colspan="2">
       <img src="findimagebyid/${employee.id}" height="200" weight="160">
       <br>
       <a href="finddocumentbyid/${employee.id}" target="_blank">View Document</a>
       </td>
      </tr>
      <tr>
        <td align="right">ID:</td>
        <td><input type="text" name="id" value="${employee.id}" readonly="readonly"></td>
      </tr>
       <tr>
        <td align="right">Name:</td>
        <td><input type="text" name="name" value="${employee.name}"></td>
      </tr>
       <tr>
        <td align="right">Designation:</td>
        <td><input type="text" name="designation" value="${employee.designation}"></td>
      </tr>
       <tr>
        <td align="right">Company:</td>
        <td><input type="text" name="company" value="${employee.company}"></td>
      </tr>
       <tr>
        <td align="right">Salary:</td>
        <td><input type="text" name="salary" value="${employee.salary}"></td>
      </tr>
      <tr>
      <tr>
        <td align="right">Change Image:</td>
        <td><input type="file" name="image"></td>
      </tr>
      <tr>
        <td align="right">Change Document:</td>
        <td><input type="file" name="document"></td>
      </tr>
      <tr>
        <td colspan="2" align="center">
        <input type="submit" name="b1" value="Update">
        </td>
      </tr>
    </table>
    </form>
</body>
</html>