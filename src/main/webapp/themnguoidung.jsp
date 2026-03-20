<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Thêm người dùng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

    <script>
        function toggleRole() {
            var role = document.getElementById("role").value;
            var formNV = document.getElementById("form-nv");
            var formKH = document.getElementById("form-kh");

            // Sử dụng d-none (display: none) của Bootstrap
            if (role === "NHANVIEN") {
                formNV.classList.remove("d-none");
                formKH.classList.add("d-none");
            } else if (role === "KHACHHANG") {
                formKH.classList.remove("d-none");
                formNV.classList.add("d-none");
            } else {
                formNV.classList.add("d-none");
                formKH.classList.add("d-none");
            }
        }
    </script>
</head>
<body class="bg-light">

<div class="container py-5">
    <div class="row justify-content-center">
        <div class="col-md-7 col-lg-6">
            <div class="card shadow border-0 rounded-3">
                <div class="card-header bg-primary text-white py-3">
                    <h4 class="mb-0 text-center fw-bold"><i class="fas fa-user-plus me-2"></i>Thêm Người Dùng</h4>
                </div>
                
                <div class="card-body p-4 p-sm-5">
                    
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger d-flex align-items-center mb-4">
                            <i class="fas fa-exclamation-circle me-2"></i>
                            <div>${error}</div>
                        </div>
                    </c:if>

                    <form action="ThemNguoiDungAdminController" method="post">
                        
                        <h5 class="text-secondary border-bottom pb-2 mb-3">Tài khoản</h5>
                        
                        <div class="mb-3">
                            <label class="form-label fw-bold">Tên đăng nhập:</label>
                            <input type="text" name="username" class="form-control" placeholder="Nhập username..." required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Mật khẩu:</label>
                            <input type="password" name="password" class="form-control" placeholder="Nhập mật khẩu..." required>
                        </div>

                        <div class="mb-4">
                            <label class="form-label fw-bold text-primary">Loại tài khoản:</label>
                            <select name="role" id="role" class="form-select form-select-lg border-primary" onchange="toggleRole()" required>
                                <option value="">-- Chọn loại tài khoản --</option>
                                <option value="NHANVIEN">Nhân viên</option>
                                <option value="KHACHHANG">Khách hàng</option>
                            </select>
                        </div>

                        <div id="form-nv" class="d-none animate-fade-in p-3 bg-light rounded border-start border-danger border-4">
                            <h5 class="text-danger fw-bold"><i class="fas fa-user-tie me-2"></i>Thông tin nhân viên</h5>
                            <hr>
                            <div class="mb-3">
                                <label class="form-label">Họ tên:</label>
                                <input type="text" name="tenNV" class="form-control" placeholder="Nguyễn Văn A">
                            </div>
                            <div class="mb-2">
                                <label class="form-label">Số điện thoại:</label>
                                <input type="text" name="soDienThoai" class="form-control" placeholder="09XXXX...">
                            </div>
                        </div>

                        <div id="form-kh" class="d-none animate-fade-in p-3 bg-light rounded border-start border-success border-4">
                            <h5 class="text-success fw-bold"><i class="fas fa-user me-2"></i>Thông tin khách hàng</h5>
                            <hr>
                            <div class="mb-3">
                                <label class="form-label">Họ tên:</label>
                                <input type="text" name="tenKH" class="form-control" placeholder="Trần Thị B">
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Số điện thoại:</label>
                                <input type="text" name="soDienThoaiKH" class="form-control" placeholder="09xxxxxxxx">
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Email:</label>
                                <input type="email" name="email" class="form-control" placeholder="Email@..">
                            </div>
                            <div class="mb-2">
                                <label class="form-label">Địa chỉ:</label>
                                <input type="text" name="diaChiKH" class="form-control" placeholder="Địa chỉ">
                            </div>
                        </div>

                        <hr class="my-4">

                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary btn-lg shadow">
                                <i class="fas fa-save me-2"></i>Xác nhận thêm
                            </button>
                            <a href="QuanLyNguoiDungAdminController" class="btn btn-link text-decoration-none text-muted mt-2">
                                Quay lại danh sách
                            </a>
                        </div>
                    </form>

                </div>
            </div>
        </div>
    </div>
</div>

<style>
    .animate-fade-in {
        animation: fadeIn 0.4s ease-in;
    }
    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(-10px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>