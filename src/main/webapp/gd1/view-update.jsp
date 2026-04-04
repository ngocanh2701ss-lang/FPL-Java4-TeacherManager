
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 26/3/2026
  Time: 7:20 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Sứa nhân viên</title>
</head>
<body>
<h1>Sửa nhân viên</h1>
<form action="/nhan-vien/them" method="post">
    Id: <input type="text" name="id" value="${nhanVien.id}" readonly>
    Trạng thái:
    Hoạt động: <input type="radio" name="trangThai" value="true" ${nhanVien.trangThai == true ? "checked" : ""}>
    Không họat động: <input type="radio" name="trangThai" value="false" ${nhanVien.trangThai == false ? "checked" : ""}>
    <br>
    Họ tên: <input type="text" name="hoTen" value="${nhanVien.hoTen}"> <br>
    Phòng ban: <input type="text" name="phongBan" value="${nhanVien.phongBan}"> <br>
    Lượng: <input type="number" name="luong" value="${nhanVien.luong}"><br>
    <button type="submit">Save</button>
</form>
</body>
</html>
