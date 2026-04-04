<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Ánh Baby
  Date: 2/4/2026
  Time: 8:11 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<h1>Thêm Bác sĩ</h1>
<form action="/bac-si/them" method="post">
    Tên bác sĩ: <input type="text" name="tenBacSi"> <br>
    Tuổi: <input type="number" name="tuoi"> <br>
    Giới tính:
    Nam: <input type="radio" name="gioiTinh" value="true">
    Nữ: <input type="radio" name="gioiTinh" value="false">
    <br>
<%--    Bệnh viện:--%>
<%--    <select name="benhVienId">--%>
<%--        <c:forEach items="${listBenhVien}" var="bv">--%>
<%--            &lt;%&ndash; Gọi bv.id (chữ i thường cho khớp với Entity đã sửa) &ndash;%&gt;--%>
<%--            <option value="${bv.id}">--%>
<%--                    ${bv.tenBenhVien}--%>
<%--            </option>--%>
<%--        </c:forEach>--%>
<%--    </select>--%>
    Bệnh viện:
    <select name="benhVienId">
        <c:forEach items="${listBenhVien}" var="bv">
            <option value="${bv.id}" label="${bv.tenBenhVien}"></option>
        </c:forEach>
    </select>
    <button>Save</button>
</form>
bảng thông tin:
<table border="1">
    <thead>
        <tr>
            <th>Id</th>
            <th>Tên bác sĩ</th>
            <th>Tuổi</th>
            <th>Giới tính</th>
            <th>Tên bệnh viện</th>
            <th>Địa chỉ</th>
            <th>hành động</th>
        </tr>
    </thead>
        <tbody>
            <c:forEach items="${listBacSi}" var="bs">
                <tr>
                    <td>${bs.id}</td>
                    <td>${bs.tenBacSi}</td>
                    <td>${bs.tuoi}</td>
                    <td>${bs.gioiTinh == true ? "1" : " 0"}</td>
                    <td>${bs.benhVien.tenBenhVien}</td>
                    <td>${bs.benhVien.diaChi}</td>
                    <td>
                        <a href="/bac-si/xoa?id=${bs.id}">Xóa</a>
                        <a href="/bac-si/view-update?id=${bs.id}">view update</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
</table>
</body>
</html>
