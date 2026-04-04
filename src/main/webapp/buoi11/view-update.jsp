<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Sửa Bác Sĩ</title>
</head>
<body>
<h1>Sửa bác sĩ</h1>
<form action="/bac-si/sua" method="post">
    Id: <input type="text" name="id" value="${bacSi.id}" readonly> <br>

    Tên bác sĩ: <input type="text" name="tenBacSi" value="${bacSi.tenBacSi}"> <br>

    Tuổi: <input type="number" name="tuoi" value="${bacSi.tuoi}"> <br>

    Giới tính:
    <input type="radio" name="gioiTinh" value="true" ${bacSi.gioiTinh == true ? "checked" : ""}> Nam
    <input type="radio" name="gioiTinh" value="false" ${bacSi.gioiTinh == false ? "checked" : ""}> Nữ
<%--    <br>--%>
<%--    <select name="benhVienId">--%>
<%--        <c:forEach items="${listBenhVien}" var="bv">--%>
<%--            <option value="${bv.id}" ${bacSi.benhVien.id == bv.id ? "selected" : ""}>--%>
<%--                    ${bv.tenBenhVien}--%>
<%--            </option>--%>
<%--        </c:forEach>--%>
<%--    </select>--%>
    <br>
    Bệnh viện:
    <select name="benhVienId">
        <c:forEach items="${listBenhVien}" var="bv">
                <option value="${bv.id}" label="${bv.tenBenhVien}" ${bacSi.benhVien.id == bv.id ? "selected" : ""}></option>
        </c:forEach>
    </select>
    <button type="submit">Cập nhật</button>
</form>
</body>
</html>