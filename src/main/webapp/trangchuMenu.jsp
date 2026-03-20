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
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
<title>Coffee Chill</title>
</head>
<body>
	<nav
		class="navbar navbar-expand-lg navbar-light bg-light shadow-sm sticky-top">
		<div class="container">
			<a class="navbar-brand d-flex align-items-center"
				href="TrangChuController"> <img
				src="${pageContext.request.contextPath}/images/CoffeeLogo.jpg"
				alt="Logo" width="40" height="40"
				class="d-inline-block align-text-top me-2"> 
				<span class="fw-bold text-brown" style="color: #6F4E37;">COFFEE CHILL</span>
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
					<li class="nav-item"><a class="nav-link active" aria-current="page" href="MenuController">Menu</a></li>
					<li class="nav-item"><a class="nav-link" href="LichSuMuaController">Đơn hàng</a></li>

				</ul>

				<div class="d-flex align-items-center">
					<form class="d-none d-md-flex me-3" action="MenuController">
						<input class="form-control form-control-sm me-2" type="text"
							name="key" placeholder="Tìm cà phê..." aria-label="Search">
					</form>

					<a href="HienThiGioController"
						class="btn btn-outline-dark position-relative"> 
						<i class="bi bi-cart3"></i> Giỏ hàng <span
						class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">${sessionScope.gh.tongHangTrongGio()}
					</span>
					</a>

				</div>
			</div>
		</div>
		<div class="d-flex align-items-center mx-3">
		    <c:choose>
		        <c:when test="${empty sessionScope.user}">
		            <a href="DangNhapController" class="btn btn-outline-dark btn-sm px-3 rounded-pill">
		                <i class="bi bi-box-arrow-in-right me-1"></i> Đăng nhập
		            </a>
		        </c:when>
		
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
	<div class="row">
		<div class="col-md-3">
			<div class="card shadow-sm border-0">
				<div class="card-header text-white"
					style="background-color: #4b3832;">
					<h6 class="mb-0 text-uppercase fw-bold"
						style="letter-spacing: 1px;">
						<i class="fas fa-list-ul me-2"></i> Danh mục menu
					</h6>
				</div>

				<div class="list-group list-group-flush">
					<c:forEach var="item" items="${dsLoai}">
						<a href="MenuController?idLoai=${item.maLoai}"
							class="list-group-item list-group-item-action d-flex justify-content-between align-items-center py-3 px-4 border-bottom"
							style="transition: all 0.2s ease-in-out; color: #5d4037; font-weight: 500;"
							onmouseover="this.style.backgroundColor='#fff3e0'; this.style.color='#e67e22'; this.style.paddingLeft='30px';"
							onmouseout="this.style.backgroundColor='#fff'; this.style.color='#5d4037'; this.style.paddingLeft='24px';">

							<span>${item.tenLoai}</span> <small
							class="fas fa-chevron-right text-muted"
							style="font-size: 0.7rem;"></small>
						</a>
					</c:forEach>
				</div>
			</div>
		</div>
		<div class="col-md-9">
			<div class="row g-4">
				<c:forEach var="item" items="${dsMon}">
					<c:if test="${item.trangThai}">
						<div class="col-md-4 mb-4">
							<div class="card h-100 shadow-sm rounded-4 overflow-hidden">

								<img src="${pageContext.request.contextPath}/images/${item.anh}"
									class="card-img-top" alt="${item.tenMon}"
									style="height: 220px; object-fit: cover;">

								<div class="card-body">
									<h5 class="card-title">${item.tenMon}</h5>
									<p class="card-text text-muted">${item.moTa}</p>
								</div>

								<div class="card-footer bg-white border-0">
									<span class="text-danger fw-bold"> 
										<fmt:formatNumber value="${item.gia}" /> đ
									</span>
									<a href="GioHangController?maMon=${item.maMon}&tenMon=${item.tenMon}&gia=${item.gia}
										&soLuong=1&image=${item.anh}">
										<button class="btn btn-outline-primary btn-sm float-end">
											<i class="bi bi-cart-plus"></i> Thêm
										</button>	
									</a>
																	
								</div>

							</div>
						</div>

					</c:if>
				</c:forEach>

			</div>
		</div>

	</div>
</body>
</html>