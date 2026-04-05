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
    <title>Sửa giáo viên</title>
</head>
<body>


<h1>Sửa giáo viên</h1>
<form action="/giao-vien/sua" method="post">
    Id: <input type="text" name="id" value="${giaoVien.id}" readonly>
    Tên giáo viên: <input type="text" name="ten" value="${giaoVien.ten}"> <br>
    Năm sinh: <input type="number" name="namSinh" value="${giaoVien.namSinh}"> <br>
    Tình trạng:
    Hoạt động: <input type="radio" name="tinhTrang" value="true" ${giaoVien.tinhTrang == true ? "checked" : ""}>
    Không Hoạt động: <input type="radio" name="tinhTrang" value="false" ${giaoVien.tinhTrang == false ? "checked" : ""}> <br>
    Tên trường:
    Khoa học:
    <select name="khoaHocId">
        <c:forEach items="${listKhoaHoc}" var="kh">
            <option value="${kh.id}" label="${kh.ten}" ${giaoVien.khoaHoc.id == kh.id ? "selected" : ""}></option>
        </c:forEach>
    </select>
    <br>
    <button>Save</button>
</form>
</body>
</html>
