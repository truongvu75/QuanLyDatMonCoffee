<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thêm món</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-4">
	<c:if test="${not empty error}">
	    <div class="alert alert-danger mt-2" role="alert">
	        ${error}
	    </div>
	</c:if>
	
    <h3 class="text-center mb-4">Thêm món mới</h3>

    <form action="ThemMonAdminController" method="post" enctype="multipart/form-data" class="card p-4 shadow-sm">

        <div class="mb-3">
            <label class="form-label">Tên món</label>
            <input type="text" name="tenMon" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Giá (VND)</label>
            <input type="number" name="gia" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Mô tả</label>
            <textarea name="moTa" class="form-control" rows="3"></textarea>
        </div>

        <div class="mb-3">
            <label class="form-label">Loại món</label>
            <select name="maLoai" class="form-select" required>
                <option value="">-- Chọn loại --</option>
                <c:forEach var="l" items="${dsLoai}">
                    <option value="${l.maLoai}">${l.tenLoai}</option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label">Ảnh món</label>
            <input type="file" name="anh" class="form-control" accept="image/*" required>
        </div>

        <div class="text-end">
            <a href="QuanLyMonAdminController" class="btn btn-secondary">Quay lại</a>
            <button class="btn btn-success" type="submit">Thêm món</button>
        </div>

    </form>
</div>

</body>
</html>
	
</body>
</html>