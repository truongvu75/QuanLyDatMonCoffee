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
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<title>Đăng ký tài khoản</title>
</head>
<body>
	<div class="container d-flex justify-content-center align-items-center py-5">
    <div class="card shadow p-4 border-0 rounded-4" style="width: 100%; max-width: 450px;">
        
        <div class="text-center mb-4">
            <h3 class="fw-bold d-flex align-items-center justify-content-center">
                <i class="bi bi-person-circle me-2"></i> Đăng Ký
            </h3>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger py-2 small">${error}</div>
        </c:if>
        
        <c:if test="${not empty msg}">
            <div class="alert alert-success py-2 small">${msg}</div>
        </c:if>

        <form action="DangKyController" method="post">
            <div class="mb-3">
                <label class="form-label text-secondary small fw-bold">Tên đăng nhập</label>
                <input type="text" name="username" class="form-control p-2 shadow-sm" placeholder="Nhập tên đăng nhập" required>
            </div>

            <div class="mb-3">
                <label class="form-label text-secondary small fw-bold">Mật khẩu</label>
                <input type="password" name="password" class="form-control p-2 shadow-sm" placeholder="Nhập mật khẩu" required>
            </div>

            <div class="mb-3">
                <label class="form-label text-secondary small fw-bold">Họ tên</label>
                <input type="text" name="ten" class="form-control p-2 shadow-sm" placeholder="Nhập họ tên" required>
            </div>

            <div class="mb-3">
                <label class="form-label text-secondary small fw-bold">Số điện thoại</label>
                <input type="text" name="sdt" class="form-control p-2 shadow-sm" placeholder="Nhập số điện thoại" required>
            </div>
            
            <div class="mb-3">
                <label class="form-label text-secondary small fw-bold">Email</label>
                <input type="email" name="email" class="form-control p-2 shadow-sm" required>
            </div>

            <div class="mb-4">
                <label class="form-label text-secondary small fw-bold">Địa chỉ</label>
                <input type="text" name="diaChi" class="form-control p-2 shadow-sm" placeholder="Nhập địa chỉ" required>
            </div>

            <div class="row g-2">
                <div class="col-6">
                    <button type="submit" class="btn btn-dark w-100 fw-bold py-2 shadow-sm">Đăng ký</button>
                </div>
                <div class="col-6">
                    <a href="DangNhapController" class="btn btn-secondary w-100 fw-bold py-2 shadow-sm bg-opacity-50 border-0" style="background-color: #a4abb5;">Hủy</a>
                </div>
            </div>

            <div class="text-center mt-4">
                <span class="small">Đã có tài khoản? <a href="DangNhapController" class="text-decoration-none">Đăng nhập</a></span>
            </div>
        </form>
    </div>
</div>

</body>
</html>