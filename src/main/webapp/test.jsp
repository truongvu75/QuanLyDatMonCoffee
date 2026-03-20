<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<title>Insert title here</title>
</head>
<body>
	<nav
		class="navbar navbar-expand-lg navbar-light bg-light shadow-sm sticky-top">
		<div class="container">
			<a class="navbar-brand d-flex align-items-center" href="#"> <img
				src="https://img.icons8.com/plasticine/100/coffee-beans.png"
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
					<li class="nav-item"><a class="nav-link active"
						aria-current="page" href="#">Trang chủ</a></li>
					<li class="nav-item"><a class="nav-link" href="#">Thực đơn</a>
					</li>
					<li class="nav-item"><a class="nav-link" href="#">Khuyến
							mãi</a></li>
					<li class="nav-item"><a class="nav-link" href="#">Về chúng
							tôi</a></li>
				</ul>

				<div class="d-flex align-items-center">
					<form class="d-none d-md-flex me-3">
						<input class="form-control form-control-sm me-2" type="search"
							placeholder="Tìm cà phê..." aria-label="Search">
					</form>

					<a href="#" class="btn btn-outline-dark position-relative"> <i
						class="bi bi-cart3"></i> Giỏ hàng <span
						class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
							2 </span>
					</a>
				</div>
			</div>
		</div>
	</nav>
</body>
</html>