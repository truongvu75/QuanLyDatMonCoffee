<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Lịch sử mua</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
	<nav
		class="navbar navbar-expand-lg navbar-light bg-light shadow-sm sticky-top">
		<div class="container">
			<a class="navbar-brand d-flex align-items-center"
				href="TrangChuController"> <img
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
						href="TrangChuController">Trang chủ</a></li>
					<li class="nav-item"><a class="nav-link"
						aria-current="page" href="MenuController">Menu</a></li>
					<li class="nav-item"><a class="nav-link active"
						href="LichSuMuaController">Đơn hàng</a></li>

				</ul>

				<div class="d-flex align-items-center">
					<form class="d-none d-md-flex me-3" action="MenuController">
						<input class="form-control form-control-sm me-2" type="text"
							name="key" placeholder="Tìm cà phê..." aria-label="Search">
					</form>

					<a href="HienThiGioController"
						class="btn btn-outline-dark position-relative"> <i
						class="bi bi-cart3"></i> Giỏ hàng <span
						class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">${sessionScope.gh.tongHangTrongGio()}
					</span>
					</a>

				</div>
			</div>
		</div>
		<div class="d-flex align-items-center mx-3">
		    <c:choose>
		        <%-- Nếu chưa đăng nhập --%>
		        <c:when test="${empty sessionScope.user}">
		            <a href="DangNhapController" class="btn btn-outline-dark btn-sm px-3 rounded-pill">
		                <i class="bi bi-box-arrow-in-right me-1"></i> Đăng nhập
		            </a>
		        </c:when>
		
		        <%-- Nếu đã đăng nhập thành công --%>
		        <c:otherwise>
		            <div class="dropdown">
		                <a class="nav-link dropdown-toggle d-flex align-items-center" href="#" id="userDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
		                    <div class="avatar-sm me-2 d-flex align-items-center justify-content-center bg-brown text-white rounded-circle" style="width: 32px; height: 32px; background-color: #6F4E37;">
		                        <i class="bi bi-person-fill"></i>
		                    </div>
		                    <span class="fw-medium text-dark">Chào, ${sessionScope.kh.hoTen}</span>
		                </a>
		                <ul class="dropdown-menu dropdown-menu-end shadow border-0" aria-labelledby="userDropdown">
		                    <li><a class="dropdown-item" href="LichSuMuaController"><i class="bi bi-bag-check me-2"></i>Đơn hàng đã mua</a></li>
		                    <li><hr class="dropdown-divider"></li>
		                    <li><a class="dropdown-item text-danger" href="DangXuatController"><i class="bi bi-box-arrow-right me-2"></i>Đăng xuất</a></li>
		                </ul>
		            </div>
		        </c:otherwise>
		    </c:choose>
		</div>
	</nav>

	<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow border-0 rounded-4">
                <div class="card-header bg-primary text-white text-center rounded-top-4">
                    <h5 class="mb-0">
                        <i class="bi bi-search"></i>
                        Tra cứu đơn hàng
                    </h5>
                    <small>Nhập mã đơn để xem trạng thái</small>
                </div>

                <div class="card-body p-4">

                    <form action="LichSuMuaController" method="get">
                        <div class="mb-3">
                            <label class="form-label fw-semibold">
                                Mã đơn hàng
                            </label>
                            <input type="text"
                                   name="maHoaDon"
                                   class="form-control form-control-lg"
                                   placeholder="VD: HD12345"
                                   required>
                        </div>
                        
                        <div class="mb-3">
                            <label class="form-label fw-semibold">
                               Số điện thoại nhận hàng
                            </label>
                            <input type="text"
                                   name="soDienThoai"
                                   class="form-control form-control-lg"
                                   required>
                        </div>

                        <button type="submit"
                                class="btn btn-primary w-100 rounded-pill py-2">
                            <i class="bi bi-search"></i>
                            Tìm đơn hàng
                        </button>
                    </form>

                </div>

                <div class="card-footer text-center text-muted small">
                    Nếu bạn đã đăng nhập, hệ thống sẽ tự động hiển thị lịch sử mua
                </div>
            </div>

        </div>
    </div>
</div>
	
</body>
</html>