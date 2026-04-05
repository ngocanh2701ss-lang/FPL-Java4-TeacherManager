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
    <h1>Thêm giáo viên</h1>
<form action="/giao-vien/them" method="post">
    Tên giáo viên: <input type="text" name="ten"> <br>
    Năm sinh: <input type="number" name="namSinh"> <br>
    Tình trạng:
    Hoạt động: <input type="radio" name="tinhTrang" value="true">
    Không hoạt động: <input type="radio" name="tinhTrang" value="false"> <br>
    Khoa học:
    <select name="khoaHocId">
        <c:forEach items="${listKhoaHoc}" var="kh">
            <option value="${kh.id}" label="${kh.ten}"></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>
</form>

<table border="1">
    <thead>
        <tr>
            <th>Id</th>
            <th>Tên giáo viên</th>
            <th>Năm sinh</th>
            <th>Tình trạng</th>
            <th>KhoaHoc.ten</th>
<%--            <th>KhoaHoc.</th>--%>
<%--            <th>Địa chỉ</th>--%>
            <th>Actions</th>
        </tr>
    </thead>
        <tbody>
            <c:forEach items="${listGiaoVien}" var="gv">
                <tr>
                    <td>${gv.id}</td>
                    <td>${gv.ten}</td>
                    <td>${gv.namSinh}</td>
                    <td>${gv.tinhTrang == true ? "1" : "0"}</td>
                    <td>${gv.khoaHoc.ten}</td>
<%--                    <td>${gv.truongHoc.diaChi}</td>--%>
                    <td>
                        <a href="/giao-vien/xoa?id=${gv.id}">Xóa</a>
                        <a href="/giao-vien/view-update?id=${gv.id}">view update</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
</table>
</body>
</html>
