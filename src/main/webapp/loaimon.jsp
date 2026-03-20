<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
<title>Xin chào admin</title>
</head>
<body>
	<nav
		class="navbar navbar-expand-lg navbar-light bg-light shadow-sm sticky-top">
		<div class="container">
			<a class="navbar-brand d-flex align-items-center"
				href="TrangChuAdminController"> <img
				src="${pageContext.request.contextPath}/images/CoffeeLogo.jpg"
				alt="Logo" width="40" height="40"
				class="d-inline-block align-text-top me-2"> <span
				class="fw-bold text-brown" style="color: #6F4E37;">COFFEE CHILL</span>
			</a>

			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNav"
				aria-controls="navbarNav" aria-expanded="false"
				aria-label="Toggle navigation">
				<span class="navbar-toggler-icon"></span>
			</button>

			<div class="collapse navbar-collapse" id="navbarNav">
				<ul class="navbar-nav mx-auto">
					<li class="nav-item"><a class="nav-link" aria-current="page"
						href="TrangChuAdminController">Trang chủ</a></li>
					<li class="nav-item"><a class="nav-link"
						href="QuanLyHoaDonAdminController">Quản lý hóa đơn</a></li>
					<li class="nav-item"><a class="nav-link"
						href="QuanLyMonAdminController">Quản lý món</a></li>
					<li class="nav-item"><a class="nav-link active"
						href="QuanLyLoaiAdminController">Quản lý loại món</a></li>
					<li class="nav-item"><a class="nav-link"
						href="QuanLyNguoiDungAdminController">Quản lý người dùng</a></li>
				</ul>

				<div class="d-flex align-items-end">

					<a href="DangXuatController"
						class="btn btn-outline-danger position-relative"> <i
						class="bi bi-box-arrow-right"></i> Đăng xuất<span> </span>
					</a>

				</div>
			</div>
		</div>
	</nav>

	<p class="d-flex justify-content-end mt-2 pe-2 fw-bold text-secondary">Tổng số loại: ${fn:length(dsLoai)}</p>
	<div class="container">
		<c:if test="${not empty msg}">
			<div class="alert alert-success mt-2" role="alert">${msg}</div>
		</c:if>

		<div class="d-flex justify-content-between align-items-center mb-3">
			<h3 class="fw-bold">Quản lý loại</h3>

			<!-- Nút thêm loại -->
			<a href="ThemLoaiAdminController" class="btn btn-success"> <i
				class="bi bi-plus-circle"></i> Thêm loại mới
			</a>
		</div>

		<table
			class="table table-bordered table-hover text-center align-middle">
			<thead class="table-primary">
				<tr>
					<th>STT</th>
					<th>Mã loại</th>
					<th>Tên loại</th>
					<th>Hành động</th>
				</tr>
			</thead>

			<tbody>
				<c:forEach var="m" items="${dsLoai}" varStatus="stt">
					<tr>
						<td>${stt.index +1}</td>
						<td>${m.maLoai}</td>
						<td>${m.tenLoai}</td>

						<!-- Nút sửa xóa -->
						<td><a href="SuaLoaiAdminController?maLoai=${m.maLoai}"
							class="btn btn-primary btn-sm"> <i
								class="bi bi-pencil-square"></i> Sửa
						</a></td>
					</tr>
				</c:forEach>
			</tbody>

		</table>
	</div>
</body>
</html>