<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
<title>Quản lý người dùng</title>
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
					<li class="nav-item"><a class="nav-link"
						aria-current="page" href="TrangChuAdminController">Trang chủ</a></li>
					<li class="nav-item"><a class="nav-link"
						href="QuanLyHoaDonAdminController">Quản lý hóa đơn</a></li>
					<li class="nav-item"><a class="nav-link"
						href="QuanLyMonAdminController">Quản lý món</a></li>
					<li class="nav-item"><a class="nav-link"
						href="QuanLyLoaiAdminController">Quản lý loại món</a></li>
					<li class="nav-item"><a class="nav-link active"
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

	<div class="card shadow-sm border-0 mt-4">
	<c:if test="${not empty sessionScope.msg}">
	    <div class="alert alert-success">${sessionScope.msg}</div>
	    <c:remove var="msg" scope="session" />
	</c:if>
	    <div class="card-header bg-white py-3 d-flex justify-content-between">
	        <h5 class="mb-0 fw-bold text-primary"><i class="fas fa-users me-2"></i>Danh sách người dùng</h5>
	        <a href="ThemNguoiDungAdminController" class="btn btn-success shadow-sm">
                <i class="bi bi-plus-circle"></i> Thêm người dùng mới
            </a>
	    </div>
	    <div class="table-responsive">
	        <table class="table table-hover align-middle mb-0">
	            <thead class="table-light">
	                <tr>
	                    <th class="ps-4">ID</th>
	                    <th>Họ Tên</th>
	                    <th>Địa Chỉ</th>
	                    <th>SĐT</th>
	                    <th>Email</th>
	                    <th>Username</th>
	                    <th class="text-center">Vai trò</th>
	                </tr>
	            </thead>
	            <tbody>
	                <c:forEach var="u" items="${dsNguoiDung}">
	                    <tr>
	                        <td class="ps-4 fw-bold text-secondary">${u.id}</td>
	                        <td>
	                            <div class="fw-bold">${u.hoTen}</div>
	                        </td>
	                       	<td><c:out value="${u.diaChi}" default="N/A" /></td>
	                        <td>${u.soDT}</td>
	                        <td><c:out value="${u.email}" default="N/A" /></td>
	                        <td><code class="text-dark">${u.username}</code></td>
	                        <td class="text-center">
	                            <c:choose>
	                                <c:when test="${u.role == 'NHANVIEN'}">
	                                    <span class="badge rounded-pill bg-danger-subtle text-danger border border-danger px-3">
	                                        <i class="fas fa-user-tie me-1"></i> Nhân Viên
	                                    </span>
	                                </c:when>
	                                <c:otherwise>
	                                    <span class="badge rounded-pill bg-primary-subtle text-primary border border-primary px-3">
	                                        <i class="fas fa-user me-1"></i> Khách Hàng
	                                    </span>
	                                </c:otherwise>
	                            </c:choose>
	                        </td>
	                    </tr>
	                </c:forEach>
	            </tbody>
	        </table>
	    </div>
	</div>
</body>
</html>