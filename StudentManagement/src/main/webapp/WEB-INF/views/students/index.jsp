<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Danh sách sinh viên</title>
</head>
<body>
<h1>Danh sách sinh viên</h1>

<c:if test="${not empty message}">
  <p style="color: green;">${message}</p>
</c:if>

<c:if test="${not empty error}">
  <p style="color: red;">${error}</p>
</c:if>

<form action="/students" method="get">
  <input type="text" name="q" value="${q}" placeholder="Tìm theo ID/Tên"/>
  <select name="sort">
    <option value="id" ${sort == 'id' ? 'selected' : ''}>ID</option>
    <option value="name" ${sort == 'name' ? 'selected' : ''}>Tên</option>
    <option value="gpa" ${sort == 'gpa' ? 'selected' : ''}>GPA</option>
  </select>
  <select name="dir">
    <option value="asc" ${dir == 'asc' ? 'selected' : ''}>Tăng</option>
    <option value="desc" ${dir == 'desc' ? 'selected' : ''}>Giảm</option>
  </select>
  <input type="submit" value="Tìm"/>
</form>

<table border="1">
  <tr>
    <th>ID</th><th>Tên</th><th>GPA</th><th>Hạng</th><th>Action</th>
  </tr>
  <c:forEach var="student" items="${students}">
    <tr>
      <td><c:out value="${student.id}"/></td>
      <td><c:out value="${student.name}"/></td>
      <td><c:out value="${student.gpa}"/></td>
      <td><c:out value="${student.rank}"/></td>
      <td>
        <a href="/students/${student.id}">Chi tiết</a> |
        <a href="/students/${student.id}/edit">Sửa</a> |
        <form action="/students/${student.id}/delete" method="post" style="display:inline;">
          <button type="submit" onclick="return confirm('Xác nhận xóa?')">Xóa</button>
        </form>
      </td>
    </tr>
  </c:forEach>
</table>

<c:forEach begin="1" end="${totalPages}" var="i">
  <a href="/students?page=${i}&size=${size}&q=${q}&sort=${sort}&dir=${dir}" ${page == i ? 'style="font-weight:bold"' : ''}>${i}</a>
</c:forEach>

<a href="/students/add">Thêm sinh viên</a>
</body>
</html>