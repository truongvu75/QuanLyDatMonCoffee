<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css"
	rel="stylesheet">
<title>Xin chào admin</title>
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
				class="fw-bold text-brown" style="color: #6F4E37;">COFFEE CHILL</span>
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
						aria-current="page" href="TrangChuAdminController">Trang chủ</a></li>
					<li class="nav-item"><a class="nav-link"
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

	<div class="container mt-4">

		<div class="row g-4">

			<div class="col-md-7">
				<div class="card shadow-sm p-3">
					<h5 class="text-center fw-bold mb-2">Doanh thu theo ngày trong tháng</h5>

					<div style="height: 300px;">
						<canvas id="chartDoanhThu"></canvas>
					</div>

					<h6 class="text-center mt-3">
						TỔNG DOANH THU: <span class="text-success fw-bold"> <fmt:formatNumber value="${tongDTThang}"></fmt:formatNumber> đ
						</span>
					</h6>
				</div>
			</div>

			<div class="col-md-5">
				<div class="card shadow-sm p-3">
					<h5 class="text-center fw-bold mb-2">Doanh thu theo tháng trong năm</h5>
					<div style="height: 300px;">
						<canvas id="chartDoanhThuNam"></canvas>
					</div>
					<h6 class="text-center mt-3">
						TỔNG DOANH THU NĂM: <span class="text-success fw-bold"> <fmt:formatNumber value="${tongDTNam}"></fmt:formatNumber> đ
						</span>
					</h6>
				</div>
			</div>

		</div>

	</div>

	<script>
			    const labels = [
			        <c:forEach begin="1" end="${ngayTrongThang}" var="i">
			            ${i}<c:if test="${i < ngayTrongThang}">,</c:if>
			        </c:forEach>
			    ];
			
			    const data = [
			        <c:forEach begin="1" end="${ngayTrongThang}" var="i">
			            ${doanhThuThang[i]}<c:if test="${i < ngayTrongThang}">,</c:if>
			        </c:forEach>
			    ];
			</script>


	<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

	<script>
			    const ctx = document.getElementById('chartDoanhThu').getContext('2d');
			
			    new Chart(ctx, {
			        type: 'bar',
			        data: {
			            labels: labels,
			            datasets: [{
			                label: "Doanh thu ngày (VND)",
			                data: data,
			                borderWidth: 1,
			                barThickness: 10,
			                maxBarThickness: 14,
			                borderColor: "rgba(75, 192, 192, 1)",
			                backgroundColor: "rgba(75, 192, 192, 0.4)"
			            }]
			        },
			        options: {
			            responsive: true,
			            maintainAspectRatio: false,
			            layout: {
			                padding: {
			                    top: 10,
			                    bottom: 10
			                }
			            },
			            scales: {
			                x: {
			                    ticks: {
			                        autoSkip: false,
			                        
			                        font: { size: 10 }
			                    }
			                },
			                y: {
			                    beginAtZero: true,
			                    ticks: {
			                        font: { size: 10 },
			                        callback: value => value.toLocaleString()
			                    }
			                }
			            }
			        }
			    });
			</script>

	<script>
			    const labelsNam = [
			        "T1","T2","T3","T4","T5","T6","T7","T8","T9","T10","T11","T12"
			    ];
			
			    const dataNam = [
			        <c:forEach begin="1" end="12" var="i">
			            ${doanhThuNam[i]}<c:if test="${i < 12}">,</c:if>
			        </c:forEach>
			    ];
			</script>

	<script>
			const ctx2 = document.getElementById('chartDoanhThuNam').getContext('2d');
			
			new Chart(ctx2, {
			    type: 'bar',
			    data: {
			        labels: labelsNam,
			        datasets: [{
			            label: "Doanh thu theo tháng (VND)",
			            data: dataNam,
			            borderWidth: 1,
			            backgroundColor: "rgba(54, 162, 235, 0.5)",
			            borderColor: "rgba(54, 162, 235, 1)",
			            barThickness: 20
			        }]
			    },
			    options: {
			        responsive: true,
			        maintainAspectRatio: false,
			        scales: {
			            y: { beginAtZero: true }
			        }
			    }
			});
			</script>

</body>
</html>