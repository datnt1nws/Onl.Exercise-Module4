<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Thêm sinh viên</title></head>
<body>
<h1>Thêm sinh viên</h1>
<form action="/students/add" method="post">
  <label>ID: </label>
  <input type="text" name="id" value="${student.id}"/>
  <c:if test="${not empty errors.id}">
    <span style="color:red">${errors.id}</span>
  </c:if><br/>

  <label>Tên: </label>
  <input type="text" name="name" value="${student.name}"/>
  <c:if test="${not empty errors.name}">
    <span style="color:red">${errors.name}</span>
  </c:if><br/>

  <label>GPA: </label>
  <input type="number" step="0.1" name="gpa" value="${student.gpa}"/>
  <c:if test="${not empty errors.gpa}">
    <span style="color:red">${errors.gpa}</span>
  </c:if><br/>

  <button type="submit">Thêm</button>
</form>
<a href="/students">Quay lại</a>
</body>
</html>