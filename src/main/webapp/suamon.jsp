<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Sửa món</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">

    <h3 class="text-center mb-4">Sửa món</h3>

    <!-- Hiển thị thông báo lỗi -->
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <!-- Hiển thị thông báo thành công -->
    <c:if test="${not empty msg}">
        <div class="alert alert-success">${msg}</div>
    </c:if>

    <form action="SuaMonAdminController" method="post" enctype="multipart/form-data" class="border p-4 rounded bg-white">
		
		<input type="hidden" name="anhcu" value="${mon.anh}">
        <!-- gửi maMon để update -->
        <input type="hidden" name="maMon" value="${mon.maMon}">

        <div class="mb-3">
            <label class="form-label">Tên món:</label>
            <input type="text" class="form-control" name="tenMon" value="${mon.tenMon}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Giá (VNĐ):</label>
            <input type="number" class="form-control" name="gia" value="${mon.gia}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Mô tả:</label>
            <textarea class="form-control" name="moTa" rows="3">${mon.moTa}</textarea>
        </div>

        <div class="mb-3">
            <label class="form-label">Loại món:</label>
            <select name="maLoai" class="form-select" required>
                <c:forEach var="l" items="${dsLoai}">
                    <option value="${l.maLoai}" ${l.maLoai == mon.maLoai ? "selected" : ""}>${l.tenLoai}</option>
                </c:forEach>
            </select>
        </div>

        <!-- Trạng thái món -->
        <div class="mb-3">
            <label class="form-label">Trạng thái:</label>
            <select name="trangThai" class="form-select">
                <option value="true"  ${mon.trangThai ? "selected" : ""}>Còn bán</option>
                <option value="false" ${!mon.trangThai ? "selected" : ""}>Ngừng bán</option>
            </select>
        </div>

        <!-- upload ảnh -->
        <div class="mb-3">
            <label class="form-label">Ảnh hiện tại:</label><br>
            <img src="images/${mon.anh}" alt="" style="width:150px; border:1px solid #ccc;">
        </div>

        <div class="mb-3">
            <label class="form-label">Chọn ảnh mới (nếu muốn thay):</label>
            <input type="file" name="anhmoi" class="form-control">
        </div>

        <button type="submit" class="btn btn-primary">Cập nhật</button>
        <a href="QuanLyMonAdminController" class="btn btn-secondary">Quay lại</a>

    </form>
</div>

</body>
</html>
