<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<title>Thêm loại</title>
</head>
<body>
	<div class="container py-5">
		<div class="row justify-content-center">
			<div class="col-12 col-md-8 col-lg-5">
				<div class="card border-0 shadow-sm">
					<div class="card-body p-4 p-sm-5">

						<h3 class="card-title text-center mb-4 fw-bold text-primary">
							Thêm Loại Món</h3>

						<c:if test="${not empty error}">
							<div class="alert alert-danger alert-dismissible fade show"
								role="alert">
								<strong>Lỗi!</strong> ${error}
								<button type="button" class="btn-close" data-bs-dismiss="alert"
									aria-label="Close"></button>
							</div>
						</c:if>

						<c:if test="${not empty msg}">
							<div class="alert alert-success alert-dismissible fade show"
								role="alert">
								<strong>Thành công!</strong> ${msg}
								<button type="button" class="btn-close" data-bs-dismiss="alert"
									aria-label="Close"></button>
							</div>
						</c:if>

						<form action="ThemLoaiAdminController" method="post">
							<div class="form-floating mb-4">
								<input type="text" name="tenLoai" class="form-control"
									id="tenLoaiInput" placeholder="Tên loại món" required>
								<label for="tenLoaiInput">Tên loại món</label>
							</div>

							<div class="d-grid gap-2">
								<button type="submit" class="btn btn-primary btn-lg">Xác nhận thêm</button>
								<a href="QuanLyLoaiAdminController" class="btn btn-link text-decoration-none text-secondary">Quay lại danh sách </a>
							</div>
						</form>

					</div>
				</div>
			</div>
		</div>
	</div>
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>