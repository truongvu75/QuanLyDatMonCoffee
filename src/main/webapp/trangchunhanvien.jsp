<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">

<title>Nhân viên</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</head>

<body class="bg-light">

	<!-- NAVBAR -->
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
	                <li class="nav-item"><a class="nav-link active" href="TrangChuNhanVienController">Trang chủ</a></li>
	                <li class="nav-item"><a class="nav-link" href="MenuMonNhanVienController">Menu món</a></li>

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

	<div class="container-fluid mt-4 px-4">
		
		<c:if test="${not empty param.msg}">
		    <div class="alert alert-success alert-dismissible fade show" role="alert">
		        <i class="bi bi-check-circle-fill me-2"></i>
		        <c:choose>
		            <c:when test="${param.msg == 'success'}">
		                Cập nhật trạng thái đơn hàng thành công
		            </c:when>
		            <c:otherwise>
		                Thao tác thành công
		            </c:otherwise>
		        </c:choose>
		        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
		    </div>
		</c:if>
		
		<c:if test="${not empty param.error}">
		    <div class="alert alert-danger alert-dismissible fade show" role="alert">
		        <i class="bi bi-exclamation-triangle-fill me-2"></i>
		        <c:choose>
		            <c:when test="${param.error == 'error'}">
		                Cập nhật trạng thái đơn hàng thất bại
		            </c:when>
		            <c:otherwise>
		                Có lỗi xảy ra, vui lòng thử lại
		            </c:otherwise>
		        </c:choose>
		        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
		    </div>
		</c:if>
		
		
		<h3 class="fw-bold text-primary mb-3">
			<i class="bi bi-receipt-cutoff me-2"></i>Danh sách đơn hàng hôm nay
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

							<td>
								<form
									action="${pageContext.request.contextPath}/TrangChuNhanVienController"
									method="post">
									<input type="hidden" name="action" value="capNhatTrangThai">
									<input type="hidden" name="maHoaDon" value="${hd.maHoaDon}">

									<select name="trangThai"
										class="form-select form-select-sm text-uppercase fw-bold
                                    ${hd.trangThai == 'CHO_THANH_TOAN' || hd.trangThai == 'CHO_XAC_NHAN' ? 'bg-warning' : ''}
                                    ${hd.trangThai == 'DANG_PHA_CHE' || hd.trangThai == 'DANG_GIAO' ? 'bg-primary text-white' : ''}
                                    ${hd.trangThai == 'DA_GIAO' ? 'bg-success text-white' : ''}
                                    ${hd.trangThai == 'DA_HUY' ? 'bg-danger text-white' : ''}"
										onchange="this.form.submit()"
										${hd.trangThai == 'DA_GIAO' || hd.trangThai == 'DA_HUY' ? 'disabled' : ''}>

										<!-- BANK -->
										<c:if
											test="${hd.hinhThucThanhToan == 'BANK' && hd.trangThai == 'CHO_THANH_TOAN'}">
											<option value="CHO_THANH_TOAN" selected>CHỜ THANH
												TOÁN</option>
											<option value="DANG_PHA_CHE">XÁC NHẬN - PHA CHẾ</option>
											<option value="DANG_GIAO">ĐANG GIAO</option>
											<option value="DA_GIAO">ĐÃ GIAO</option>
										</c:if>

										<!-- COD -->
										<c:if
											test="${hd.hinhThucThanhToan == 'COD' && hd.trangThai == 'CHO_XAC_NHAN'}">
											<option value="CHO_XAC_NHAN" selected>CHỜ XÁC NHẬN</option>
											<option value="DANG_PHA_CHE">XÁC NHẬN - PHA CHẾ</option>
											<option value="DANG_GIAO">ĐANG GIAO</option>
											<option value="DA_GIAO">ĐÃ GIAO</option>
										</c:if>

										<c:if test="${hd.trangThai == 'DANG_PHA_CHE'}">
											<option value="DANG_PHA_CHE" selected>ĐANG PHA CHẾ</option>
											<option value="DANG_GIAO">ĐANG GIAO</option>
											<option value="DA_GIAO">ĐÃ GIAO</option>
										</c:if>

										<c:if test="${hd.trangThai == 'DANG_GIAO'}">
											<option value="DANG_GIAO" selected>ĐANG GIAO</option>
											<option value="DA_GIAO">ĐÃ GIAO</option>
										</c:if>

										<c:if test="${hd.trangThai == 'DA_GIAO'}">
											<option selected>ĐÃ GIAO</option>
										</c:if>

										<c:if test="${hd.trangThai == 'DA_HUY'}">
											<option selected>ĐÃ HỦY</option>
										</c:if>
									</select>
								</form>
							</td>

							<td><a
								href="${pageContext.request.contextPath}/ChiTietDonNhanVienController?maHoaDon=${hd.maHoaDon}"
								class="btn btn-outline-primary btn-sm fw-bold"> <i
									class="bi bi-eye"></i> Chi tiết
							</a></td>

						</tr>
					</c:forEach>
				</tbody>
			</table>
		</div>
	</div>

	<script>
    let dangThaoTac = false;
    let timer;

    ["click", "keydown", "mousemove", "wheel"].forEach(e => {
        document.addEventListener(e, () => {
            dangThaoTac = true;
            clearTimeout(timer);
            timer = setTimeout(() => {
                dangThaoTac = false;
            }, 3000);	//sau 3s k thao tác => rảnh set thao tác = false
        });
    });

    setInterval(() => {
        if (!dangThaoTac) {
            location.reload();
        }
    }, 7000);
</script>

</body>
</html>
