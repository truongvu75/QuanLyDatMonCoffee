package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class DangXuatController
 */
@WebServlet("/DangXuatController")
public class DangXuatController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public DangXuatController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);

		if (session != null) {
			// Xóa các attribute chung
			session.removeAttribute("user");
			session.removeAttribute("role");

			// Xóa dữ liệu riêng theo role (nếu có)
			String role = (String) session.getAttribute("role");

			if ("NHANVIEN".equals(role)) {
				session.removeAttribute("nv");
			} else if ("KHACH".equals(role)) {
				session.removeAttribute("kh");
			}

			session.invalidate();
		}

		// Chuyển hướng về trang đăng nhập
		response.sendRedirect("TrangChuController");

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
