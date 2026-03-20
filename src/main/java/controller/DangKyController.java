package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bo.KhachHangBO;
import bo.TaiKhoanBO;
import model.KhachHang;
import model.TaiKhoan;

/**
 * Servlet implementation class DangKyController
 */
@WebServlet("/DangKyController")
public class DangKyController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public DangKyController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("dangky.jsp").forward(request, response);

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		try {
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			String ten = request.getParameter("ten");
			String sdt = request.getParameter("sdt");
			String diaChi = request.getParameter("diaChi");
			String mail = request.getParameter("email");

			TaiKhoanBO tkBO = new TaiKhoanBO();
			KhachHangBO khBO = new KhachHangBO();

			// Kiểm tra username tồn tại
			if (tkBO.usernameExists(username)) {
				request.setAttribute("error", "Tên đăng nhập đã tồn tại!");
				request.getRequestDispatcher("dangky.jsp").forward(request, response);
				return;
			}

			// Tạo tài khoản trước
			long maTK = tkBO.themTaiKhoanReturnId(new TaiKhoan(0, username, password, "KHACHHANG"));
			if (maTK == 0) {
				request.setAttribute("error", "Lỗi khi tạo tài khoản!");
				request.getRequestDispatcher("dangky.jsp").forward(request, response);
				return;
			}

			// Lưu thông tin khách hàng
			boolean ok = khBO.themKhachHang(new KhachHang(0, ten, diaChi, sdt, mail, maTK));

			if (!ok) {
				request.setAttribute("error", "Lỗi khi lưu thông tin khách hàng!");
				request.getRequestDispatcher("dangky.jsp").forward(request, response);
				return;
			}
			
			request.setAttribute("msg", "Đăng ký tài khoản thành công! Hãy đăng nhập");
			request.getRequestDispatcher("dangky.jsp").forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
