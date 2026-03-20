<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Giỏ Hàng</title>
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
					<li class="nav-item"><a class="nav-link"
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
	
	<div class="container mt-3">
    <h2 class="mb-4">🛒 Giỏ hàng của bạn</h2>

    <c:if test="${empty sessionScope.gh}">
        <div class="alert alert-warning">
            Giỏ hàng đang trống!
        </div>
    </c:if>
	
	<c:if test="${not empty sessionScope.msg}">
	    <div class="alert alert-success alert-dismissible fade show">
	        ${sessionScope.msg}
	        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
	    </div>
	
	    <c:remove var="msg" scope="session"/>
	</c:if>
	<c:if test="${not empty sessionScope.error}">
	    <div class="alert alert-danger alert-dismissible fade show">
	        ${sessionScope.error}
	        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
	    </div>
	
	    <c:remove var="error" scope="session"/>
	</c:if>
	
	
    <c:if test="${not empty sessionScope.gh}">
        <table class="table table-bordered align-middle text-center">
            <thead class="table-secondary">
                <tr>
                    <th>Ảnh</th>
                    <th>Tên món</th>
                    <th>Giá</th>
                    <th>Số lượng</th>
                    <th>Thành tiền</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>

            <c:forEach var="item" items="${sessionScope.gh.getGioHang()}">
                <tr>
                    <!-- Ảnh -->
                    <td>
                        <img src="images/${item.anh}" width="80" height="80" class="rounded">
                    </td>

                    <!-- Tên món -->
                    <td>${item.tenMon}</td>

                    <!-- Giá -->
                    <td><fmt:formatNumber value="${item.gia}"></fmt:formatNumber>đ</td>

                    <!-- Số lượng (SỬA) -->
                    <td>
                        <form action="SuaXoaHangController" method="post" class="d-flex align-items-center justify-content-center gap-2">
						
						    <input type="hidden" name="action" value="update">
						    <input type="hidden" name="id" value="${item.maMon}">
						
						    <span class="badge bg-secondary fs-6">
						        Hiện tại: ${item.soLuong}
						    </span>
						
						    <input type="number"
						           name="soluong"
						           class="form-control form-control-sm w-25"
						           min="0"
						           placeholder="SL thêm"
						           required>
						
						    <button type="submit" class="btn btn-sm btn-primary">
						        <i class="fa-solid fa-plus"></i> Thêm
						    </button>
						</form>

                    </td>

                    <!-- Thành tiền -->
                    <td><span class="text-success fw-bold"><fmt:formatNumber value="${item.thanhTien}"></fmt:formatNumber> đ</span></td>

                    <!-- Xóa -->
                    <td>
                        <a href="SuaXoaHangController?action=delete&id=${item.maMon}"
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Xóa món này khỏi giỏ?')">
                           <i class="fa-sharp fa-solid fa-trash"></i> Xóa
                        </a>
                    </td>
                </tr>
            </c:forEach>

            </tbody>
        </table>

        <div class="text-end">
            <h4>Tổng tiền: <span class="text-danger"><fmt:formatNumber value="${sessionScope.gh.tongTienTrongGio()}"></fmt:formatNumber>đ</span></h4>
        </div>

        <a href="DatHangController" class="btn btn-lg btn-success fw-bold position-fixed bottom-0 start-50 translate-middle-x mb-4 shadow-lg px-4 rounded-pill">
		    <i class="fa-solid fa-truck me-2"></i> Đặt hàng
		</a>

    </c:if>
</div>
	
</body>
</html>