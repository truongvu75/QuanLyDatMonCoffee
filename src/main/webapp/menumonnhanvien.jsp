<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Nhân viên</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

</head>

<body class="bg-light">

	<nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm sticky-top">
	    <div class="container">
	        <a class="navbar-brand d-flex align-items-center" href="TrangChuNhanVienController"> 
	            <img src="${pageContext.request.contextPath}/images/CoffeeLogo.jpg" alt="Logo" width="40" height="40" class="d-inline-block align-text-top me-2"> 
	            <span class="fw-bold text-brown" style="color: #6F4E37;">COFFEE CHILL</span>
	        </a>
	
	        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
	            <span class="navbar-toggler-icon"></span>
	        </button>
	
	        <div class="collapse navbar-collapse" id="navbarNav">
	            <ul class="navbar-nav mx-auto">
	                <li class="nav-item"><a class="nav-link" href="TrangChuNhanVienController">Trang chủ</a></li>
	                <li class="nav-item"><a class="nav-link active" href="MenuMonNhanVienController">Menu món</a></li>

	            </ul>
	
	            <div class="d-flex align-items-center">
	                <c:choose>
	                    <c:when test="${sessionScope.role == 'NHANVIEN'}">
	                        <span class="me-3 text-secondary">
	                            <i class="bi bi-person-badge me-1"></i>
	                            Chào, <strong>${sessionScope.nv.hoTen}</strong>
	                        </span>
	                        <a href="DangXuatController" class="btn btn-outline-danger btn-sm">
	                            <i class="bi bi-box-arrow-right"></i> Đăng xuất
	                        </a>
	                    </c:when>
	                    <c:otherwise>
	                        <a href="DangNhapController" class="btn btn-primary btn-sm">Đăng nhập</a>
	                    </c:otherwise>
	                </c:choose>
	            </div>
	        </div>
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
						<a href="MenuMonNhanVienController?idLoai=${item.maLoai}"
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