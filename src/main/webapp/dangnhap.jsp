<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Đăng Nhập</title>

<link
	href="https://cdn.jsdelivr.net/npm/tailwindcss@2.2.19/dist/tailwind.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css"
	rel="stylesheet">
</head>

<body class="bg-gray-100 flex items-center justify-center h-screen">

	<div class="bg-white p-8 rounded-lg shadow-lg w-full max-w-md">

		<h2 class="text-2xl font-bold mb-4 text-center">
			<i class="bi bi-person-circle"></i> Đăng Nhập
		</h2>

		<form method="POST" action="DangNhapController">

			<div class="mb-4">
				<label class="block text-gray-700 mb-2">Tên đăng nhập</label> <input
					type="text" name="username" class="w-full p-2 border rounded"
					placeholder="Nhập tên đăng nhập" value="${username}" required>
			</div>

			<div class="mb-4">
				<label class="block text-gray-700 mb-2">Mật khẩu</label> <input
					type="password" name="password" class="w-full p-2 border rounded"
					placeholder="Nhập mật khẩu" required>
			</div>

			<c:if test="${not empty errorCaptcha}">
				<div class="alert alert-warning alert-dismissible fade show"
					role="alert">
					<strong>${errorCaptcha}</strong> 
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
			</c:if>

			<c:if test="${not empty error}">
				<div class="alert alert-danger alert-dismissible fade show"
					role="alert">
					<strong>Đăng nhập không thành công!</strong> ${error}
					<button type="button" class="btn-close" data-bs-dismiss="alert"></button>
				</div>
			</c:if>

			<!-- Captcha -->
			<c:if test="${showCaptcha}">
				<div class="mb-4 text-center">
					<img src="${pageContext.request.contextPath}/captcha.jpg"
						class="mb-2 mx-auto border rounded"> <input type="text"
						name="answer" class="w-full p-2 border rounded"
						placeholder="Nhập captcha" required>
				</div>
			</c:if>

			<!-- Buttons -->
			<div class="flex justify-between">
				<button type="submit"
					class="bg-black text-white py-2 px-4 rounded hover:bg-gray-800">
					Đăng Nhập</button>

				<a href="TrangChuController"
					class="bg-gray-400 text-white py-2 px-4 rounded hover:bg-gray-500">
					Hủy </a>
			</div>

			<div class="text-center mt-3">
				<p>
					Chưa có tài khoản? <a href="DangKyController"
						class="text-blue-500 underline">Đăng ký</a>
				</p>
			</div>

		</form>
	</div>

</body>
</html>
