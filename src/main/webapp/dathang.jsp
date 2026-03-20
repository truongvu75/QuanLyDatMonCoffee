<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Xác nhận đặt hàng</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
	<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
	<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>

<body class="bg-light">

<div class="container mt-5">
    <h3 class="mb-4 fw-bold text-center">🧾 Xác nhận đặt hàng</h3>

    <form action="DatHangController" method="post">
		<div class="row">

	    <div class="col-md-7">
	        <div class="card mb-4 shadow-sm">
	            <div class="card-header fw-bold bg-light">☕ Thông tin đơn hàng</div>
	            <div class="card-body p-0">
	                <table class="table table-bordered align-middle text-center mb-0">
	                    <thead class="table-secondary">
	                        <tr>
	                            <th>Ảnh</th>
	                            <th>Tên món</th>
	                            <th>Số lượng</th>
	                            <th>Giá</th>
	                            <th>Thành tiền</th>
	                        </tr>
	                    </thead>
	                    <tbody>
	                        <c:forEach items="${sessionScope.gh.getGioHang()}" var="item">
	                            <tr>
	                                <td>
	                                    <img src="images/${item.anh}" width="70" class="rounded">
	                                </td>
	                                <td>${item.tenMon}</td>
	                                <td>${item.soLuong}</td>
	                                <td><fmt:formatNumber value="${item.gia}"></fmt:formatNumber>đ</td>
	                                <td class="fw-bold text-danger"><fmt:formatNumber value="${item.thanhTien}"></fmt:formatNumber>đ</td>
	                            </tr>
	                        </c:forEach>
	                    </tbody>
	                </table>
	            </div>
	        </div>
	    </div>
	
	    <div class="col-md-5">
	        <div class="card mb-4 shadow-sm">
	            <div class="card-header fw-bold bg-warning">💳 Thanh toán</div>
	            <div class="card-body">
	
	                <div class="form-check mb-2">
	                    <input class="form-check-input" type="radio" name="payment"
	                           value="COD" checked onclick="toggleShipFee()">
	                    <label class="form-check-label">
	                        Thanh toán khi nhận (COD)
	                    </label>
	                </div>
	
	                <div class="form-check mb-3">
	                    <input class="form-check-input" type="radio" name="payment"
	                           value="BANK" onclick="toggleShipFee()">
	                    <label class="form-check-label">
	                        Chuyển khoản ngân hàng
	                    </label>
	                </div>
					
					<c:if test="${empty sessionScope.kh}">
		                <div id="shipFee" class="alert alert-warning small">
		                    <b>20.000đ phí ship</b>
		                </div>
					</c:if> 
					
	                <hr>
	
					<c:if test="${empty sessionScope.kh}"><c:set var="phiShip" value="20000" /></c:if> 
					<c:if test="${not empty sessionScope.kh}"><c:set var="phiShip" value="0" /></c:if> 
					<c:set var="tongDon" value="${sessionScope.gh.tongTienTrongGio()}" />
					<c:set var="tongThanhToan" value="${tongDon + phiShip}" />
	                <h6 class="text-end">
					    Tổng tiền:
					    <span class="text-danger fw-bold">
					        <fmt:formatNumber value="${tongDon}" /> đ
					        + <fmt:formatNumber value="${phiShip}" /> đ
					        = <fmt:formatNumber value="${tongThanhToan}" /> đ
					    </span>
					</h6>

	
	            </div>
	        </div>
	    </div>

</div>
        
        <!-- THÔNG TIN NGƯỜI NHẬN -->
        <div class="card mb-4 shadow-sm">
            <div class="card-header fw-bold bg-light">📦 Thông tin người nhận</div>
            <div class="card-body">
                <div class="mb-3">
                    <label class="form-label">Tên khách hàng</label>
                    <input type="text" name="tenKhach" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Địa chỉ giao hàng</label>
                    <input type="text" name="diaChi" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Số điện thoại</label>
                    <input type="tel" name="soDienThoai" class="form-control" required>
                </div>
            </div>
        </div>

        <!-- SUBMIT -->
		    <div class="mb-3 d-flex justify-content-end">
		        <a href="HienThiGioController" class="btn btn-lg btn-primary me-2">Quay lại giỏ</a>
		        <button class="btn btn-lg btn-success "> <!-- Đặt nút Đặt hàng bên phải -->
		            <i class="fa-solid fa-check"></i> Đặt hàng
		        </button>
		    </div>

    </form>
</div>

</body>
</html>
