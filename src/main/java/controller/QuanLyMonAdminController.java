package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.MonBO;
import model.Mon;

/**
 * Servlet implementation class QuanLyMonAdminController
 */
@WebServlet("/QuanLyMonAdminController")
public class QuanLyMonAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public QuanLyMonAdminController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession(false);

		if (session == null || session.getAttribute("role") == null) {
			response.sendRedirect("DangNhapController");
			return;
		}

		String role = (String) session.getAttribute("role");

		if (!"ADMIN".equals(role)) {
			response.sendRedirect("DangNhapController");
			return;
		}

		int page = 1;
		int pageSize = 10;
		try {
			MonBO mbo = new MonBO();

			String pageParam = request.getParameter("page");

			if (pageParam != null) {
				page = Integer.parseInt(pageParam);
				if (page < 1)
					page = 1;
			}

			int totalProducts = mbo.getTotalProducts();
			System.out.println("Tong so mon: " + totalProducts);
			int totalPages = (int) Math.ceil((double) totalProducts / pageSize);

			// tránh page vượt quá
			if (page > totalPages && totalPages > 0) {
				page = totalPages;
			}

			ArrayList<Mon> products = mbo.getProductsByPage(page, pageSize);

			request.setAttribute("dsMon", products);
			request.setAttribute("currentPage", page);
			request.setAttribute("totalPages", totalPages);
			request.setAttribute("totalProducts", totalProducts);

			request.getRequestDispatcher("quanlymon.jsp").forward(request, response);
		} catch (Exception e) {
			page = 1;
			e.printStackTrace();
		}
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
