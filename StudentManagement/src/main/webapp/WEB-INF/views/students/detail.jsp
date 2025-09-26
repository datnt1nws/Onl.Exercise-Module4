<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>Chi tiết sinh viên</title></head>
<body>
<h1>Chi tiết sinh viên</h1>
<p>ID: <c:out value="${student.id}"/></p>
<p>Tên: <c:out value="${student.name}"/></p>
<p>GPA: <c:out value="${student.gpa}"/></p>
<p>Hạng: <c:out value="${student.rank}"/></p>
<a href="/students">Quay lại</a> |
<a href="/students/${student.id}/edit">Sửa</a> |
<form action="/students/${student.id}/delete" method="post" style="display:inline;">
  <button type="submit" onclick="return confirm('Xác nhận xóa?')">Xóa</button>
</form>
</body>
</html>