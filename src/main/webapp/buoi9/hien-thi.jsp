<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 28/3/2026
  Time: 7:29 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Giảng viên hiển thị</title>
</head>
<body>
    <h1>Thêm giảng viên</h1>
<form action="/giang-vien/them" method="post">
    Tên giảng viên: <input type="text" name="tenGiangVien"> <br>
    Tuổi: <input type="number" name="tuoi"> <br>
    Giới tính:
    Nam: <input type="radio" name="gioiTinh" value="true">
    Nữ: <input type="radio" name="gioiTinh" value="false"> <br>
    Trường học:
    <select name="truongId">
        <c:forEach items="${listTruongHoc}" var="th">
            <option value="${th.id}" label="${th.tenTruong}"></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>
</form>

<table border="1">
    <thead>
        <tr>
            <th>Id</th>
            <th>Tên giảng viên</th>
            <th>Tuổi</th>
            <th>Giới tính</th>
            <th>Tên trường</th>
            <th>Địa chỉ</th>
            <th>Actions</th>
        </tr>
    </thead>
        <tbody>
            <c:forEach items="${listGiangVien}" var="gv">
                <tr>
                    <td>${gv.id}</td>
                    <td>${gv.tenGiangVien}</td>
                    <td>${gv.tuoi}</td>
                    <td>${gv.gioiTinh == true ? "Nam" : "Nu"}</td>
                    <td>${gv.truongHoc.tenTruong}</td>
                    <td>${gv.truongHoc.diaChi}</td>
                    <td>
                        <a href="/giang-vien/xoa?id=${gv.id}">Xóa</a>
                        <a href="/giang-vien/view-update?id=${gv.id}">view-update</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
</table>
</body>
</html>
