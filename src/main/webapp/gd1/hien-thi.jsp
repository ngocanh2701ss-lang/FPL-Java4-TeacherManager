<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 26/3/2026
  Time: 7:05 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>Thêm nhân viên</h1>
<form action="/nhan-vien/them" method="post">
    Trạng thái:
    Hoạt động: <input type="radio" name="trangThai" value="true">
    Không họat động: <input type="radio" name="trangThai" value="false">
    <br>
    Họ tên: <input type="text" name="hoTen"> <br>
    Phòng ban: <input type="text" name="phongBan"> <br>
    Lượng: <input type="number" name="luong"><br>
    <button type="submit">Save</button>
</form>
<hr>
<table border="1">
    <thead>
    <tr>
        <th>Id</th>
        <th>Trạng thái</th>
        <th>Họ tên</th>
        <th>Phòng ban</th>
        <th>Lượng</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach items="${listNhanVien}" var="nv">
        <tr>
            <td>${nv.id}</td>
            <td>${nv.trangThai == true ? "1" : "0"}</td>
            <td>${nv.hoTen}</td>
            <td>${nv.phongBan}</td>
            <td>${nv.luong}</td>
                <td>
                    <a href="/nhan-vien/xoa?id=${nv.id}">Xóa</a>
                    <a href="/nhan-vien/view-update?id=${nv.id}">view-update</a>
                </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
