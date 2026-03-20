<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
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

	<h3 class="fw-bold text-primary my-3">
		<i class="bi bi-receipt-cutoff me-2"></i>Danh sách đơn hàng
	</h3>

	<div class="table-responsive">
		<table
			class="table table-bordered table-hover align-middle text-center bg-white shadow-sm">

			<!-- HEADER -->
			<thead class="table-primary text-uppercase">
				<tr>
					<th>Mã đơn</th>
					<th>Ngày lập</th>
					<th>Khách hàng</th>
					<th>SĐT giao</th>
					<th>Địa chỉ giao</th>
					<th>Thanh toán</th>
					<th>Tổng tiền</th>
					<th>Mã nhân viên xác nhận</th>
					<th>Trạng thái</th>
					<th>Thao tác</th>
				</tr>
			</thead>

			<!-- BODY -->
			<tbody>
				<c:forEach var="hd" items="${dsHoaDon}">
					<tr>

						<td class="fw-bold">${hd.maHoaDon}</td>

						<td><fmt:formatDate value="${hd.ngayLap}"
								pattern="dd/MM/yyyy" /></td>

						<td>${hd.tenKhachHang}</td>
						<td>${hd.soDTGiao}</td>
						<td class="text-start">${hd.diaChiGiao}</td>

						<td><span
							class="badge ${hd.hinhThucThanhToan == 'BANK' ? 'bg-info' : 'bg-secondary'}">
								${hd.hinhThucThanhToan} </span></td>

						<td class="fw-bold text-danger"><fmt:formatNumber
								value="${hd.tongTien}" /> đ</td>

						<td>${hd.maNhanVien != 0 ? hd.maNhanVien : "N/A"}</td>
						<td class="text-center">
						<c:choose>
								<c:when
									test="${hd.trangThai == 'CHO_THANH_TOAN' || hd.trangThai == 'CHO_XAC_NHAN'}">
									<span
										class="badge bg-warning text-dark p-2 text-uppercase fw-bold">
										${hd.trangThai == 'CHO_THANH_TOAN' ? 'Chờ thanh toán' : 'Chờ xác nhận'}
									</span>
								</c:when>

								<c:when
									test="${hd.trangThai == 'DANG_PHA_CHE' || hd.trangThai == 'DANG_GIAO'}">
									<span
										class="badge bg-primary text-white p-2 text-uppercase fw-bold">
										${hd.trangThai == 'DANG_PHA_CHE' ? 'Đang pha chế' : 'Đang giao'}
									</span>
								</c:when>

								<c:when test="${hd.trangThai == 'DA_GIAO'}">
									<span
										class="badge bg-success text-white p-2 text-uppercase fw-bold">
										Đã giao </span>
								</c:when>

								<c:when test="${hd.trangThai == 'DA_HUY'}">
									<span
										class="badge bg-danger text-white p-2 text-uppercase fw-bold">
										Đã hủy </span>
								</c:when>

								<c:otherwise>
									<span
										class="badge bg-secondary text-white p-2 text-uppercase fw-bold">
										${hd.trangThai} </span>
								</c:otherwise>
							</c:choose></td>

						<td><a
							href="${pageContext.request.contextPath}/ChiTietDonAdminController?maHoaDon=${hd.maHoaDon}"
							class="btn btn-outline-primary btn-sm fw-bold"> <i
								class="bi bi-eye"></i> Chi tiết
						</a></td>

					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</body>
</html>