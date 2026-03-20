package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import bo.HoaDonBO;
import model.HoaDon;

/**
 * Servlet implementation class QuanLyHoaDonAdminController
 */
@WebServlet("/QuanLyHoaDonAdminController")
public class QuanLyHoaDonAdminController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QuanLyHoaDonAdminController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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

		try {
			HoaDonBO bo = new HoaDonBO();
			ArrayList<HoaDon> ds = bo.getAllHoaDon();
			
			request.setAttribute("dsHoaDon", ds);
			request.getRequestDispatcher("quanlyhoadon.jsp").forward(request, response);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
