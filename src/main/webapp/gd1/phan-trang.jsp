<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 26/3/2026
  Time: 7:23 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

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

<a href="/nhan-vien/phan-trang?page=${page - 1}">Prev</a>
<a href="/nhan-vien/phan-trang?page=${page + 1}">Next</a>

</body>
</html>
