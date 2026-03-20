<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thanh toán</title>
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
<body class="bg-light">

	<div class="container mt-5 mb-5">
		<div class="row justify-content-center">
			<div class="col-lg-6 col-md-8">

				<div class="card shadow-lg border-0 rounded-4">

					<div
						class="card-header bg-gradient bg-success text-white text-center rounded-top-4">
						<h4 class="mb-0">
							<i class="bi bi-qr-code-scan"></i> Thanh toán chuyển khoản
						</h4>
						<small>Quét mã QR để hoàn tất đơn hàng</small>
					</div>

					<div class="card-body p-4 text-center">

						<!-- Mã đơn -->
						<div class="mb-3">
							<span class="badge bg-secondary fs-6"> Mã đơn hàng:
								#${hoaDon.maHoaDon} </span>
						</div>

						<div class="mb-4">
							<div class="fs-6 text-muted">Tổng tiền cần thanh toán</div>
							<div class="fs-2 fw-bold text-success">
								<fmt:formatNumber value="${hoaDon.tongTien}" />
								đ
							</div>
						</div>

						<div class="border rounded-4 p-3 bg-white shadow-sm mb-4">
							<img class="img-fluid" style="max-width: 260px"
								src="https://img.vietqr.io/image/VCB-123456789-compact2.png
                             ?amount=${hoaDon.tongTien}
                             &addInfo=Thanh toan don hang ${hoaDon.maHoaDon}
                             &accountName=NGUYEN VAN A"
								alt="QR thanh toán">
						</div>

						<p class="text-muted small mb-4">
							<i class="bi bi-phone"></i> Sử dụng ứng dụng ngân hàng hoặc ví
							điện tử để quét mã
						</p>

						<div class="alert alert-warning text-start rounded-4">
							<div class="fw-bold mb-1">
								<i class="bi bi-info-circle"></i> Nội dung chuyển khoản
							</div>
							<div class="bg-white p-2 rounded fw-bold text-danger text-center">
								THANH TOAN DON DH${hoaDon.maHoaDon}</div>
							<div class="small mt-2 text-muted">
								Vui lòng nhập <b>đúng nội dung</b> để hệ thống xử lý nhanh hơn
							</div>
						</div>

						<a href="LichSuMuaController"
							class="btn btn-outline-primary w-100 rounded-pill py-2"> <i
							class="bi bi-receipt"></i> Xem trạng thái đơn hàng
						</a>

					</div>

					<div class="card-footer text-center text-muted small">Cảm ơn
						bạn đã mua hàng ❤️</div>

				</div>

			</div>
		</div>
	</div>

</body>

</html>
