<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 30/3/2026
  Time: 11:09 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Sửa giảng viên</title>
</head>
<body>


<h1>Sửa giảng viên</h1>
<form action="/giang-vien/sua" method="post">
    Id: <input type="text" name="id" value="${giangVien.id}" readonly>
    Tên giảng viên: <input type="text" name="tenGiangVien" value="${giangVien.tenGiangVien}"> <br>
    Tuổi: <input type="number" name="tuoi" value="${giangVien.tuoi}"> <br>
    Giới tính:
    Nam: <input type="radio" name="gioiTinh" value="true" ${giangVien.gioiTinh == true ? "checked" : ""}>
    Nữ: <input type="radio" name="gioiTinh" value="false" ${giangVien.gioiTinh == false ? "checked" : ""}> <br>
    Tên trường:
    Trường học:
    <select name="truongId">
        <c:forEach items="${listTruongHoc}" var="th">
            <option value="${th.id}" label="${th.tenTruong}" ${giangVien.truongHoc.id == th.id ? "selected" : ""}></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>
</form>
</body>
</html>
