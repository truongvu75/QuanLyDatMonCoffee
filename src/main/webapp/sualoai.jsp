<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<title>Sửa loại</title>
</head>
<body>
	<h3>Sửa loại món</h3>

	<c:if test="${not empty error}">
		<div class="alert alert-danger">${error}</div>
	</c:if>

	<c:if test="${not empty msg}">
		<div class="alert alert-success">${msg}</div>
	</c:if>

	<form action="SuaLoaiAdminController" method="post"
		class="border p-4 rounded bg-white">

		<input type="hidden" name="maLoai" value="${loai.maLoai}">

		<div class="mb-3">
			<label class="form-label">Tên loại:</label> <input type="text"
				name="tenLoai" class="form-control" value="${loai.tenLoai}" required>
		</div>

		<button class="btn btn-primary">Cập nhật</button>
		<a href="QuanLyLoaiAdminController" class="btn btn-secondary">Quay lại</a>

	</form>

</body>
</html>