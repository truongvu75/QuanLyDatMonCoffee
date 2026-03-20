<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css"
	rel="stylesheet">
<title>Quản lý hóa đơn</title>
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
				class="fw-bold text-brown" style="color: #6F4E37;">COFFEE
					CHILL</span>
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
					<li class="nav-item"><a class="nav-link active"
						href="QuanLyHoaDonAdminController">Quản lý hóa đơn</a></li>
					<li class="nav-item"><a class="nav-link"
						href="QuanLyMonAdminController">Quản lý món</a></li>
					<li class="nav-item"><a class="nav-link"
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

	<div class="container mt-4">
	    <h3 class="text-center mb-4">Chi tiết hóa đơn</h3>
	    <table class="table table-bordered table-hover align-middle text-center">
	        <thead class="table-primary">
	            <tr>
	                <th>Mã chi tiết</th>
	                <th>Tên món</th>
	                <th>Mã hóa đơn</th>
	                <th>Số lượng</th>
	                <th>Giá</th>
	            </tr>
	        </thead>
	        <tbody>
	        	<c:set var="tong" value="0"/>
	            <c:forEach var="ct" items="${ds}">
				    <tr>
				        <td>${ct.maChiTiet}</td>
				        <td>${ct.tenMon}</td>
				        <td>${ct.maHoaDon}</td>
				        <td class="fw-bold">${ct.soLuong}</td>
				        <td class="text-danger fw-bold"><fmt:formatNumber value="${ct.gia}"></fmt:formatNumber> đ</td>
				        
				        <c:set var="tam" value="${ct.soLuong * ct.gia}"/>
				        <c:set var="tong" value="${tong + tam}"/>
				    </tr>
				</c:forEach>
	        </tbody>
	    </table>
	    <div class="fw-bold d-flex justify-content-end mt-3 mb-3">
	    	TỔNG TIỀN: <span class="text-danger ps-2"><fmt:formatNumber value="${tong}"></fmt:formatNumber> đ </span>
	    </div>
	    <div class="d-flex justify-content-end">
		    <a href="QuanLyHoaDonAdminController" class="btn btn-primary">Trở lại</a>
		</div>

	</div>
</body>
</html>